import { bancos } from '../clases/banco.js';

type Banco = {
    id: number;
    name: string;
    country: string;
};

export const Bancos = () => {
    return (
        <div>
            <h1>Lista de bancos</h1>
            <ul>
                {bancos.map((banco: Banco) => (
                    <li key={banco.id}>
                        {banco.name} - {banco.country}
                    </li>
                ))}
            </ul>
        </div>
    );
}