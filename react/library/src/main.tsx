import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.tsx'
  import {RouterProvider, Routes}   from 'react-router-dom'
import Routs from './routs.tsx'
import routs from './routs.tsx'

createRoot(document.getElementById('root')!).render(
  <RouterProvider router={routs}/>
)
