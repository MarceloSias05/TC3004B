
function saludar(nombre: string): string {
    return `Hola ${nombre}`;
}

// Función flecha LAMBDA
const saludarFlecha = (nombre: string): string => {
    return `Hola ${nombre}`;
}

const msg = saludar('Marcelo');
const msgFlecha = saludarFlecha('Marcelo');
console.log(msg);
console.log(msgFlecha); 