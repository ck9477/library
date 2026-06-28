import axios from "axios"
import { base_url } from '../config'

export const addUser = async (data: object) => {
    const res = await axios.post(`${base_url}/user/addUser`, data)
    return res
}


export const getUserByPassword = async ( data:Object) => {
    try {

        const res = await axios.post(`${base_url}/user/getUserByPassword`,data)
        return res;
    }
    catch {


        alert("משתמש לא קיים")
    }
}

