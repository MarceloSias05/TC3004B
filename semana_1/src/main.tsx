import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import './clases/string.ts'
import './clases/array.ts'
import './clases/objetos.ts'
import './clases/funciones.ts'
import './clases/import.ts'
import Variables from './variables.tsx'
import Hello from './ia/hello.tsx'
import BancosDos from './ia/bancos_dos.tsx'
import Bancos from './ia/bancos_ia.tsx'
import { Bancos as Ab} from './sin_ia/bancos.tsx'
import Funciones from './sin_ia/funciones.tsx'
import Hola from './sin_ia/hola.tsx'

createRoot(document.getElementById('root')!).render(
  <StrictMode>
      <Bancos />
          {/* ejercicio sin IA*/}
    <Ab />
    <Funciones />
    <Hola />

    {/* ejercicio con IA*/}
    <Hello />
    <Variables />
    <BancosDos />
  </StrictMode>,
)
