package com.springboot.MyToDoList.infrastructure.telegram;

import com.springboot.MyToDoList.application.dtos.TodoItemDTO;
import com.springboot.MyToDoList.application.services.TodoService;
import com.springboot.MyToDoList.infrastructure.config.BotConfig;
import com.springboot.MyToDoList.infrastructure.telegram.commands.AddTodoCommand;
import com.springboot.MyToDoList.infrastructure.telegram.commands.CompleteTodoCommand;
import com.springboot.MyToDoList.infrastructure.telegram.commands.DeleteTodoCommand;
import com.springboot.MyToDoList.infrastructure.telegram.commands.TodoCommand;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Telegram Bot Adapter — Adapter Pattern (Structural).
 * <p>
 * Adapts the Telegram Bot API (long-polling) into the internal
 * domain model. Translates incoming Telegram messages into
 * service calls and formats responses back to the user.
 * </p>
 * <p>
 * Supports 5 commands: /start, /todolist, /addtodo, /deletetodo, /done
 * </p>
 */
@Component
public class TelegramBotAdapter extends TelegramLongPollingBot {

    private final BotConfig botConfig;
    private final TodoService todoService;
    private final AddTodoCommand addTodoCommand;
    private final DeleteTodoCommand deleteTodoCommand;
    private final CompleteTodoCommand completeTodoCommand;

    /**
     * Tracks which command a user is currently executing
     * (for multi-step interactions like /addtodo).
     */
    private final Map<Long, String> userCommandState = new HashMap<>();

    /**
     * Constructs the Telegram Bot Adapter.
     *
     * @param botConfig    the bot configuration (token, name)
     * @param todoService  the application service
     */
    public TelegramBotAdapter(BotConfig botConfig, TodoService todoService) {
        super(botConfig.getToken());
        this.botConfig = botConfig;
        this.todoService = todoService;
        this.addTodoCommand = new AddTodoCommand(todoService);
        this.deleteTodoCommand = new DeleteTodoCommand(todoService);
        this.completeTodoCommand = new CompleteTodoCommand(todoService);
    }

    /** {@inheritDoc} */
    @Override
    public String getBotUsername() {
        return botConfig.getName();
    }

    /**
     * Handles incoming Telegram updates (messages).
     * Routes commands to appropriate handlers.
     *
     * @param update the incoming Telegram update
     */
    @Override
    public void onUpdateReceived(Update update) {
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }

        String messageText = update.getMessage().getText().trim();
        Long chatId = update.getMessage().getChatId();
        String response;

        // Check if user is in a multi-step command flow
        if (userCommandState.containsKey(chatId)) {
            response = handlePendingCommand(chatId, update);
        } else {
            response = handleCommand(chatId, messageText, update);
        }

        sendResponse(chatId, response);
    }

    /**
     * Routes slash commands to their handlers.
     */
    private String handleCommand(Long chatId, String messageText, Update update) {
        return switch (messageText) {
            case "/start" -> handleStart();
            case "/todolist" -> handleTodoList();
            case "/addtodo" -> {
                userCommandState.put(chatId, "addtodo");
                yield "📝 Please enter the description for your new todo:";
            }
            case "/deletetodo" -> {
                String list = handleTodoList();
                userCommandState.put(chatId, "deletetodo");
                yield list + "\n\n🗑️ Enter the ID of the todo to delete:";
            }
            case "/done" -> {
                String list = handleTodoList();
                userCommandState.put(chatId, "done");
                yield list + "\n\n✅ Enter the ID of the todo to mark as done:";
            }
            default -> "❓ Unknown command. Use /start to see available commands.";
        };
    }

    /**
     * Handles the second step of multi-step commands.
     */
    private String handlePendingCommand(Long chatId, Update update) {
        String pendingCommand = userCommandState.remove(chatId);
        TodoCommand command = switch (pendingCommand) {
            case "addtodo" -> addTodoCommand;
            case "deletetodo" -> deleteTodoCommand;
            case "done" -> completeTodoCommand;
            default -> null;
        };

        if (command != null) {
            try {
                return command.execute(update);
            } catch (Exception e) {
                return "❌ Error: " + e.getMessage();
            }
        }
        return "❌ Unknown pending command.";
    }

    /**
     * Returns the welcome message with available commands.
     */
    private String handleStart() {
        return """
                👋 Welcome to My Todo List Bot!

                Available commands:
                /todolist    - 📋 List all your todos
                /addtodo     - ➕ Add a new todo
                /deletetodo  - 🗑️ Delete a todo
                /done        - ✅ Mark a todo as completed
                /start       - 🏠 Show this help message
                """;
    }

    /**
     * Returns a formatted list of all todo items.
     */
    private String handleTodoList() {
        List<TodoItemDTO> todos = todoService.getAllTodos();
        if (todos.isEmpty()) {
            return "📋 Your todo list is empty. Use /addtodo to create one!";
        }

        return "📋 *Your Todo List:*\n\n" + todos.stream()
                .map(t -> String.format("%s #%d: %s [%s]",
                        Boolean.TRUE.equals(t.getDone()) ? "✅" : "⬜",
                        t.getId(),
                        t.getDescription(),
                        t.getStateLabel()))
                .collect(Collectors.joining("\n"));
    }

    /**
     * Sends a text response to the specified chat.
     *
     * @param chatId  the Telegram chat ID
     * @param text    the message text to send
     */
    private void sendResponse(Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);
        try {
            execute(message);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}
