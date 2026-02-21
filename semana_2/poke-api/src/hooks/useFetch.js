import { useEffect, useState } from "react";
export const useFetch = (url) => {
    const [state, setState] = useState({
        data: null,
        isLoading: true,
        hasError: null,
    })

    useEffect(() => {
        const getFetch = async () => {
            setState(prev => ({ ...prev, isLoading: true, hasError: null }));
            try {
                const resp = await fetch(url);
                if (!resp.ok) {
                    throw new Error(`HTTP error! status: ${resp.status}`);
                }
                const data = await resp.json();
                console.log('useFetch: Data loaded', { url, dataName: data.name });
                setState({
                    data,
                    isLoading: false,
                    hasError: null,
                });
            } catch (error) {
                console.error('useFetch: Error', { url, error: error.message });
                setState(prev => ({
                    ...prev,
                    isLoading: false,
                    hasError: error.message,
                }));
            }
        };
        getFetch();
    }, [url])

    return {
        data: state.data,
        isLoading: state.isLoading,
        hasError: state.hasError,
    };
}