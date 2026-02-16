import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import './clases/string.ts'
import './clases/array.ts'
import './clases/objetos.ts'
import './clases/funciones.ts'
import './clases/import.ts'
import './clases/bancos.tsx'
import Variables from './variables.tsx'
import Hello from './hello.tsx'
import BancosDos from './bancos_dos.tsx'

import { bancos } from './clases/banco.js';
import Bancos from './clases/bancos.tsx'
import 

createRoot(document.getElementById('root')!).render(
  <StrictMode>
      <Bancos />

    {/* ejercicio con IA*/}
    <Hello />
    <Variables />
    <BancosDos />
  </StrictMode>,
)
