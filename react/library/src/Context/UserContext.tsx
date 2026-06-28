import { createContext, useEffect, useState, type ReactNode } from "react";
import type { Users } from "../model/Users";
import { useNavigate } from "react-router-dom";


interface userContextType {
  user: null | Users, setUser: (u: Users) => void
}

export const UserContext = createContext<userContextType>({ user: null, setUser: (s: Users) => { } })

const userProvider = ({ children }: { children: ReactNode }) => {
  const nav = useNavigate()
  const [user, setUser] = useState<Users | null>(null);

  useEffect(() => {

    if (user == null) {
      nav("/login")
    }
    else{
      nav('/home')
    }
  }, [])
  return (<UserContext.Provider value={{ user, setUser }}>{children}</UserContext.Provider>)



}
export default userProvider