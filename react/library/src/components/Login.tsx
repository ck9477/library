import {useForm}  from 'react-hook-form'
import { addUser, getUserByPassword } from '../server/User';
import { UserContext } from '../Context/UserContext';
import { useContext } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import Stack from '@mui/material/Stack';
import TextField from '@mui/material/TextField';
import Button from '@mui/material/Button';
import SendIcon from '@mui/icons-material/Send';

export interface FormValues{
  userName:string,
  password:string
}

const Login:React.FC=()=>{


         const {user ,setUser} = useContext(UserContext);

  const {register,handleSubmit,formState:{errors}}=useForm<FormValues>();
      const navigate=useNavigate()

     const onSubmit=async(data:FormValues)=>{
      console.log("the data sends",data);
      

         const myUser=await getUserByPassword(data)
      
           setUser(myUser?.data) 
          
           {myUser?.data.userName==data.userName?navigate('/Home'):alert("the username not exist!! try again")}   
     }



  return (
    
      <form onSubmit={handleSubmit(onSubmit)} >
 <Stack gap={2} marginLeft={'25%'} width={'50%'}>
   <TextField
            id="filled-userName-input"
            label="userName"
            type="userName"
            autoComplete="current-userName"
            variant="filled"
            {...register ("userName",{required:"enter userName"})}
            />
       {errors.userName&&<p >{errors.userName.message}</p>}

<TextField
            id="filled-password-input"
            label="password"
            type="password"
            autoComplete="current-password"
            variant="filled"
             {...register("password",{required:"enter password"})}
          />
   {errors.password&&<p>{errors.password.message}</p>}

   <Button   type="submit" variant="contained" endIcon={<SendIcon />}>
  Send
</Button>
  </Stack>
      </form>
      
  )};
export default Login
