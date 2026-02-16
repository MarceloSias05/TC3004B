import { bancos } from "./banco.js";

type Banco = {
    id: number;
    name: string;
    country: string;
};

console.log(bancos);

const getBancoId = (id: number) => {
    const banco = bancos.find((b: Banco) => b.id === id);
    if (banco) {
        return banco.name;
    } else {
        return 'Banco no encontrado';
    }
}

console.log(getBancoId(1));
console.log(getBancoId(5));