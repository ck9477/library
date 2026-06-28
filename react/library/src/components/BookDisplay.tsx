import { useContext,useEffect, useState } from "react"
import type { Book } from "../model/Book"
import type { Lend } from "../model/Lend"
import { getBooks, getCommentById,addCommentById } from "../server/Book"
import type { Comments } from "../model/Comments"
import { useLocation } from "react-router-dom"
import OneBook from "./OneBook"
import Stack from "@mui/material/Stack"
const BookDisplay=()=> {
//  const {user ,setUser} = useContext(UserContext);
 const [Book,setBook] =useState<Book[]>([])
 const [Comment,setComment] =useState<Comments[]>([])
     const [lends, setLends] = useState<Lend[]>([])

 const {pathname}=useLocation()
 console.log(pathname)
useEffect(()=>{


    const func=async()=>{
        const res=await getBooks()
        setBook(res.data)
    }
    func()
},[])
  return  <>
   <div id="y"> רשימת כל הספרים</div>
   <Stack direction={'row'} flexWrap={'wrap'} gap={2}>
   {Book.map(x =><>
   <OneBook book={x}/>
   </>)}
   {Comment.map(y=>  <>
   <p >{`Author's note :${y.content}`}</p>
   </>)}
   </Stack>
    </>
}

export default BookDisplay