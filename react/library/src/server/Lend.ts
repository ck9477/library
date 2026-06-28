import { useContext } from "react";
import { base_url } from "../config";
import axios from "axios";
import { UserContext } from "../Context/UserContext";


export const Lendthisbook=async(data:Object)=>{
     const res=await axios.post(`${base_url}/lend/addLend`,data)
     return res
}
export const getLends=async(bookId:number)=>{
          const res=await axios.post(`${base_url}/lend/getlendbyid/${bookId}`)
     return res

}
export const MyLends = async (userId:number) => {
  const res = await axios.get(`${ base_url}/lend/getlendbyuserId/${userId}`)
    return res
}


