import {useForm} from 'react-hook-form'
import {yupResolver}from '@hookform/resolvers/yup'
import * as yup from "yup"
import {addUser} from '../server/User';
import TextField from '@mui/material/TextField';
import Stack from '@mui/material/Stack';
import Button from '@mui/material/Button';
  import SendIcon from '@mui/icons-material/Send';
const schema=yup.object({
  firstName: yup.string().matches(/[a-z]+/,'is not in correct format').required(),
  lastName: yup.string().matches(/[a-z]+/,'is not in correct format').required(),
  userName: yup.string().required(),
  password: yup.string().max(4).required(),
 tz: yup.string().required(),
 phoneNumber: yup.string().max(10).matches(/[0-9]+/,'is not in correct format').required(),
 mail: yup.string().required(),
 status: yup.boolean().required(),
}) 

const SignUp:React.FC=()=>{
  const {register,handleSubmit,formState:{errors}}=useForm({
    resolver:yupResolver(schema)
  });
  const onSubmit=(data:object)=>{
    console.log("the data sends" ,data);
  addUser(data)  
}
  return (
    <>
    <div id="dd"></div>
   <form onSubmit={handleSubmit(onSubmit)}>
    <Stack gap={2} marginLeft={'25%'} width={'50%'}>
   <TextField
            id="filled-userName-input"
            label="userName"
            type="userName"
            autoComplete="current-userName"
            variant="filled"
            {...register ("userName",{required:"enter userName"})}
        />

  
   {errors.userName&&<p>{errors.userName.message}</p>}
   <TextField
            id="filled-firstName-input"
            label="firstName"
            type="firstName"
            autoComplete="current-firstName"
            variant="filled"
            {...register("firstName",{required:"enter firstName"})}
          />
   {errors.firstName&&<p>{errors.firstName.message}</p>}
   <TextField
            id="filled-lastName-input"
            label="lastName"
            type="lastName"
            autoComplete="current-lastName"
            variant="filled"
            {...register("lastName",{required:"enter lastName"})}
          />
   {errors.lastName&&<p>{errors.lastName.message}</p>}
   <TextField
            id="filled-password-input"
            label="password"
            type="password"
            autoComplete="current-password"
            variant="filled"
             {...register("password",{required:"enter password"})}
          />
   {errors.password&&<p>{errors.password.message}</p>}
   <TextField
            id="filled-tz-input"
            label="tz"
            type="tz"
            autoComplete="current-tz"
            variant="filled"
            {...register("tz",{required:"enter tz"})}
          />
   {errors.tz&&<p>{errors.tz.message}</p>}
   <TextField
            id="filled-phoneNumber-input"
            label="phoneNumber"
            type="phoneNumber"
            autoComplete="current-phoneNumber"
            variant="filled"
             {...register("phoneNumber",{required:"enter phoneNumber"})}
          />
   {errors.phoneNumber&&<p>{errors.phoneNumber.message}</p>}
   <TextField
            id="filled-mail-input"
            label="mail"
            type="mail"
            autoComplete="current-mail"
            variant="filled"
             {...register("mail",{required:"enter mail"})}
          />
   {errors.mail&&<p>{errors.mail.message}</p>}
    <Button   type="submit" variant="contained"  endIcon={<SendIcon />}>
  Send
</Button>
   </Stack>
  
    </form>
    </>
  )
}

export default SignUp