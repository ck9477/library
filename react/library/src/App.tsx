import Header from "./components/Header"
import './App.css'
import { Outlet } from 'react-router-dom'
import AddBook from "./components/AddBook"


const App = () => {


  return (
    <>
       <Header />
      <Outlet />

    </>
  )

}

export default App
