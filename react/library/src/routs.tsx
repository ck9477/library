import { createBrowserRouter, Navigate } from "react-router-dom";
import App from "./App";
import Login from './components/Login';
import Lend from "./components/Lend";
import SignUp from "./components/SignUp";
import BookDisplay from "./components/BookDisplay";
import ShowMyLends from "./components/ShowMyLends";
import UserProvider from "./Context/UserContext";
import AddBook from "./components/AddBook";
import Home from "./components/Home";

const Routes = createBrowserRouter([
    {

        path: "",
        element: <UserProvider> <App /> </UserProvider>,

        children: [
            {
                path: "login",
                element: <Login />
            },
            {
                path: "home",
                element: <Home />
            },
            {
                path: "Lend",
                element: <Lend 
                />},  
            {  path: "ShowMyLends",
                element: <ShowMyLends />
            },
            {
                path: "BookDisplay",
                element: <BookDisplay />
            },
            
            {
                        path: "AddBook",
                        element: <AddBook />    
            },
            {
                      path: "AddBook",
                        element: <AddBook />
                    },

            {
                path: "SignUp",
                element: <SignUp />

            },
        ],

    }
    ,

    { path: "*", element: <Navigate to="/login" />}

])



export default Routes;