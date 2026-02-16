import { bancos } from "../clases/banco.js";

type Banco = {
    id: number;
    name: string;
    country: string;
};

// objeto tipo json, iterar el , 'a' recorre el array de objetos, mostrar el nombre de cada banco
const Bancos = () => {
    return (
        <div>
            <h1>Bancos</h1>
            <ul>
                {bancos.map((a: Banco) => (
                    <li key={a.id}>{a.name} - {a.country}</li>
                ))}
            </ul>
        </div>
    );
}

export default Bancos;