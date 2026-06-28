import { useContext, useEffect, useState } from "react"
import { MyLends } from "../server/Lend"
import type { Users } from "../model/Users"
import { getLends } from "../server/Lend"
import type { Lend } from "../model/Lend"
import {UserContext} from "../Context/UserContext"



const ShowMyLends=()=>{
  const {user ,setUser} = useContext(UserContext);
  const [myUser, setMyUser] = useState<Users>()
     const [lends, setLends] = useState<Lend[]>([])
console.log(user?.firstName);
 useEffect(()=>{
    const func=async(userId:number)=>{
        const res=await MyLends(userId)
       
                     setLends(res.data)
           
    }
     const id =user?user.id:-1
     console.log(user?.firstName);
     
      func(id);
 },[])

 return(
    <>
    
     <p>my lends</p> 
     <div id="a">
        {lends.map(x=><> <div id="x"> {x.bookName} </div>
        <div>:תאריך השאלה</div>
       {x.lendingdate}
       
        </>)}
</div>
    </>
 )
}
export default ShowMyLends