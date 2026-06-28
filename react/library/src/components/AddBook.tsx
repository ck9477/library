import {useNavigate} from 'react-router-dom'
import { useContext } from 'react';
import { UserContext } from '../Context/UserContext';
import type React from 'react'
import { useForm } from 'react-hook-form'
import type { Book } from '../model/Book';
import { addBook } from '../server/Book';
import Button from '@mui/material/Button';
import Stack from '@mui/material/Stack';
import TextField from '@mui/material/TextField';
import SendIcon from '@mui/icons-material/Send';

const AddBook : React.FC =()=>{
     const { user, setUser } = useContext(UserContext)
       const nav = useNavigate();

       const { register, handleSubmit, formState: { errors } } = useForm<Book>();
       const onSubmit = async (data: Book) => {
    console.log(data)
    console.log("הנתונים נשלחו ")
    const res = await addBook(data)
    console.log(data);

 setUser(res.data);
    { res && nav(-1) }
  };

     return(
        <>
        <form onSubmit={handleSubmit(onSubmit)}>

  <Stack gap={2} marginLeft={'25%'} width={'50%'}>
    <TextField
            id="filled-title-input"
            label="title"
            type="title"
            autoComplete="current-title"
            variant="filled"
            {...register ("title",{required:"יש להזין כותרת  "})}
           
        />
        {errors.title && <p>{errors.title.message}</p>}
        <TextField
            id="filled-author-input"
            label="author"
            type="author"
            autoComplete="current-author"
            variant="filled"
            {...register ("author",{required: "יש להזין שם מחבר  "})}
           
        />
        {errors.author && <p>{errors.author.message}</p>}
                        <TextField
            id="filled-image-input"
            label="image"
            type="String"
            autoComplete="current-image"
            variant="filled"
            {...register ("image",{required:  "יש להזין תמונה  "})}
           
        />
        {errors.image && <p>{errors.image.message}</p>} 
          
                  <TextField
            id="filled-summery-input"
            label="summery"
            type="summery"
            autoComplete="current-summery"
            variant="filled"
            {...register ("aummery",{required: "יש להזין תקציר  "})}
           
        />
        {errors.aummery && <p>{errors.aummery.message}</p>} 

                  <TextField
            id="filled-pageCount-input"
            label="pageCount"
            type="pageCount"
            autoComplete="current-pageCount"
            variant="filled"
            {...register ("pageCount",{required: "יש להזין מספר דפים  " })}
           
        />
        {errors.pageCount && <p>{errors.pageCount.message}</p>}  
         <TextField
            id="filled-categoryName-input"
            label="categoryName"
            type="categoryName"
            autoComplete="current-categoryName"
            variant="filled"
            {...register ("categoryName",{required:"יש להזין שם קטגוריה  " })}
           
        />
        {errors.categoryName && <p>{errors.categoryName.message}</p>} 
             

  <Button   type="submit" variant="contained" endIcon={<SendIcon />} >
  Send
</Button>
 </Stack>
        </form>
        </>
     )
}
export default AddBook
