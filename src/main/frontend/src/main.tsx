import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import MainPage from './pages/MainPage'

createRoot(document.getElementById('main')!).render(
  <StrictMode>
    <MainPage />
  </StrictMode>,
)
