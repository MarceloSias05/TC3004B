import React from "react";
import { bancos } from "./banco.js";

// objeto tipo json, iterar el , 'a' recorre el array de objetos, mostrar el nombre de cada banco
const Bancos = () => {
    return (
        <div>
            <h1>Bancos</h1>
            <ul>
                {bancos.map((a) => (
                    <li key={a.id}>{a.name} - {a.country}</li>
                ))}
            </ul>
        </div>
    );
}

export default Bancos;