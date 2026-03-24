import { useState, useEffect } from 'react'
import './index.css'

const API_BASE = 'http://localhost:8080/todolist'

function App() {
  const [todos, setTodos] = useState([])
  const [newItemText, setNewItemText] = useState('')

  useEffect(() => {
    fetchTodos()
  }, [])

  const fetchTodos = async () => {
    try {
      const response = await fetch(API_BASE, { cache: 'no-store' })
      if (!response.ok) {
        console.error('Failed to fetch:', response.statusText)
        return
      }
      const data = await response.json()
      setTodos(data)
    } catch (error) {
      console.error('Error fetching todos:', error)
    }
  }

  const handleAdd = async (e) => {
    e.preventDefault()
    if (!newItemText.trim()) return

    try {
      const response = await fetch(API_BASE, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ description: newItemText }),
      })
      if (response.ok) {
        setNewItemText('')
        fetchTodos()
      }
    } catch (error) {
      console.error('Error adding todo:', error)
    }
  }

  const handleDone = async (id) => {
    try {
      await fetch(`${API_BASE}/${id}/done`, {
        method: 'PUT'
      })
      fetchTodos()
    } catch (error) {
      console.error('Error marking done:', error)
    }
  }

  const handleUndo = async (id) => {
    try {
      await fetch(`${API_BASE}/${id}/undone`, {
        method: 'PUT'
      })
      fetchTodos()
    } catch (error) {
      console.error('Error undoing:', error)
    }
  }

  const handleDelete = async (id) => {
    try {
      await fetch(`${API_BASE}/${id}`, {
        method: 'DELETE'
      })
      fetchTodos()
    } catch (error) {
      console.error('Error deleting:', error)
    }
  }

  const formatDate = (dateString) => {
    if (!dateString) return ''
    const date = new Date(dateString)
    const months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"]
    
    // Add ordinal suffix 
    const d = date.getDate()
    const ordinal = d > 3 && d < 21 ? 'th' : ['th', 'st', 'nd', 'rd', 'th', 'th', 'th', 'th', 'th', 'th'][d % 10]
    
    // Format: Dec 16th 07:42:37
    return `${months[date.getMonth()]} ${d}${ordinal} ${date.toTimeString().split(' ')[0]}`
  }

  const pendingTodos = todos.filter(t => !t.done)
  const doneTodos = todos.filter(t => t.done)

  return (
    <div className="container">
      <h1 className="title">MY TODO LIST</h1>
      
      <form onSubmit={handleAdd} className="add-form">
        <input 
          type="text" 
          placeholder="New item" 
          value={newItemText}
          onChange={(e) => setNewItemText(e.target.value)}
          className="add-input"
        />
        <button type="submit" className="add-button">ADD</button>
      </form>

      <ul className="todo-list pending-list">
        {pendingTodos.map(todo => (
          <li key={todo.id} className="todo-item">
            <span className="todo-description">{todo.description}</span>
            <div className="todo-actions">
              {todo.creationTs && <span className="todo-date">{formatDate(todo.creationTs)}</span>}
              <button onClick={() => handleDone(todo.id)} className="action-button done-button">DONE</button>
            </div>
          </li>
        ))}
      </ul>

      {doneTodos.length > 0 && (
        <div className="done-section">
          <h2 className="section-title">Done items</h2>
          <ul className="todo-list">
             {doneTodos.map(todo => (
              <li key={todo.id} className="todo-item">
                <span className="todo-description done-text">{todo.description}</span>
                <div className="todo-actions">
                  {todo.creationTs && <span className="todo-date">{formatDate(todo.creationTs)}</span>}
                  <button onClick={() => handleUndo(todo.id)} className="action-button undo-button">UNDO</button>
                  <button onClick={() => handleDelete(todo.id)} className="action-button delete-button">
                    <span className="delete-icon">🗑️</span> DELETE
                  </button>
                </div>
              </li>
            ))}
          </ul>
        </div>
      )}
    </div>
  )
}

export default App
