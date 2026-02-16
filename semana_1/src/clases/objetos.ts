
const estudiante = {
    matricula: '12345',
    nombre: 'Marcelo',
    edad: 20,
    direccion: {
        ciudad: 'mty',
        cp: '64000'
    }
};

// console.log(estudiante);

const estudiante2 = {...estudiante};
estudiante2.nombre = 'edu';

console.table(estudiante);
console.table(estudiante2);