
import * as React from 'react';
import { styled } from '@mui/material/styles';
import Card from '@mui/material/Card';
import CardHeader from '@mui/material/CardHeader';
import CardContent from '@mui/material/CardContent';
import CardActions from '@mui/material/CardActions';
import Collapse from '@mui/material/Collapse';
import IconButton, {type IconButtonProps } from '@mui/material/IconButton';
import Typography from '@mui/material/Typography';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import type { Book } from '../model/Book';
import { UserContext } from '../Context/UserContext';
import { Link, useLocation } from 'react-router-dom';
import type { Lend } from '../model/Lend';
import { addCommentById, getCommentById } from '../server/Book';
import { Lendthisbook } from '../server/Lend';


interface ExpandMoreProps extends IconButtonProps {
  expand: boolean;
}
type BookProps={
  book:Book
}
const ExpandMore = styled((props: ExpandMoreProps) => {
  const { expand, ...other } = props;
  return <IconButton {...other} />;
})(({ theme }) => ({
  marginLeft: 'auto',
  transition: theme.transitions.create('transform', {
    duration: theme.transitions.duration.shortest,
  }),

}));

const  RecipeReviewCard:React.FC<BookProps>=({book})=> {
    const {pathname}=useLocation();
   const {user ,setUser} = React.useContext(UserContext);
    // const [book, setBooks] = React.useState<Book[]>([])
    const [comment, setComment] = React.useState<Comment[]>([])
    const [lends, setLends] = React.useState<Lend[]>([])
     const {state}=useLocation()
    
    



const getComments=async (book:number)=>{
    try{
const res=await getCommentById(book)
setComment(res.data)

    }
    catch{
throw Error("error")    }
}
const toLendBookById = async (book:Book) => {
      
        try {
            const data={book:book,users:user,lendingdate:new Date()}
            const res=await Lendthisbook(data)
            setLends(res.data)
            
             
        }
        catch { 
           // throw Error("error") 
           console.log("empty")    
        }
    }

const addComment=async (bookId:number)=>{
    try{
const res=await addCommentById(bookId)
setComment(res.data)
 console.log(res.data)
console.log("good")

    }
    catch{
throw Error("error")    }
}



  const [expanded, setExpanded] = React.useState(false);

 const handleExpandClick = () => {
    setExpanded(!expanded);
  
  };
  return (
    <Card sx={{width:"250px"}}>
      <CardHeader sx={{backgroundImage:`url(${book.image})`,backgroundRepeat: "no-repeat",
      backgroundSize: "cover",
       height: "200px"}}/>
      <CardContent>
        
          

        <Typography variant="h6" sx={{ color: 'text.secondary' }}>
          {book.title}
        </Typography>
        
      </CardContent>
      <CardActions disableSpacing>           
                         {(pathname=='/Lend'&&
                        <button onClick={() => toLendBookById(book)}> להשאלת הספר</button>)}
        <ExpandMore
          expand={expanded}
           onClick={handleExpandClick}
          aria-expanded={expanded}
          aria-label="show more"
        >
           
          <ExpandMoreIcon />
          
        </ExpandMore>
      </CardActions>
     
      <Collapse in={expanded} timeout="auto" unmountOnExit>
        <CardContent>
          <Typography>
          שם המחברת: {book.author}
          </Typography>
          <Typography>
            {book.pageCount}:מספר עמודים
          </Typography>
          <Typography>
           תקציר:{book.aummery}
          </Typography>
          <Typography>
            
          </Typography>
          
        </CardContent>
  { (pathname=='/Lend' && 
          <button onClick={() => toLendBookById(book)}>השאלת ספר </button>)}

      </Collapse>
    </Card>
    
  )
}
export default RecipeReviewCard