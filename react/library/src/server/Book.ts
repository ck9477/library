import axios from "axios"
import {base_url } from "../config"
import type { Book } from "../model/Book"

 export const getBooks=async()=>{
    const res=await axios.get(`${base_url}/book/getbooks`)
    return res
 }
 export const getCommentById=async (bookId:number)=>{
    const res=await axios.get(`${base_url}/comment/getCommentsByBookId/${bookId}`)
    return res
 }
 export const addCommentById=async (bookId:number)=>{
    const res=await axios.get(`${base_url}/comment/getCommentsByBookId/${bookId}`)
    return res
 }
 export const addBook=async (data:Book)=>{
    const res=await axios.post(`${base_url}/book/addBook`,data)
    return res
 }
 export const deleteThisBook = async (BookId:number) => {
    const res = await axios.delete(`${ base_url}/book/delete/${BookId}`)    
    return res
}