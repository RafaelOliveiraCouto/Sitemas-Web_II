import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import AppRouts from './components/routs/routes'

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <AppRouts />
  </StrictMode>,
)
