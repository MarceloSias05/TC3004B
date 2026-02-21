import { useState } from "react"

export const useCounter = (initialValue = 10) => {
    const [counter, setCounter] = useState(initialValue)

    // setcounter es use state
    const increment = (value = 1) => {
        setCounter((prev) => prev + value);
    }

    const decrement = (value = 1) => {
        setCounter((prev) => prev - value);
    }

    const reset = () => {
        setCounter(initialValue);
    }

    // se regresan funciones y el valor del contador
    return {
        counter,
        increment,
        decrement,
        reset,
    }
}