import { useContext } from 'react'
import { Link } from 'react-router-dom'
import { UserContext } from '../Context/UserContext'
import * as React from 'react';
import AppBar from '@mui/material/AppBar';
import Box from '@mui/material/Box';
import Toolbar from '@mui/material/Toolbar';
import Typography from '@mui/material/Typography';
import Container from '@mui/material/Container';
import AdbIcon from '@mui/icons-material/Adb';
import Button from '@mui/material/Button';
  

function Header() {
 const [anchorElNav, setAnchorElNav] = React.useState<null | HTMLElement>(null);
  const [anchorElUser, setAnchorElUser] = React.useState<null | HTMLElement>(null);

   const{user,setUser}=useContext(UserContext);
  
  return (
    <>
    <AppBar position="static">
      <Container maxWidth="xl">
        <Toolbar disableGutters>
          <AdbIcon sx={{ display: { xs: 'flex', md: 'none' }, mr: 1 }} />
         <Typography
            variant="h6"
            noWrap
            component="a"
            href="#app-bar-with-responsive-menu"
            sx={{
              mr: 2,
              display: { xs: 'none', md: 'flex' },
              fontFamily: 'monospace',
              fontWeight: 700,
              letterSpacing: '.3rem',
              color: 'white',
              textDecoration: 'none',
            }}
          >
            my library
          </Typography>
          
          <Box sx={{ flexGrow: 1, display: { xs: 'none', md: 'flex' } }}>
       <Button  sx={{ my: 1, color: 'white', display: 'block' }}> {!user && <Link id="link" to={"signUp"}>הרשמה </Link>}</Button>
       <Button  sx={{ my: 1, color: 'white', display: 'block' }}>{!user && <Link id="link" to={"Login"}>כניסה </Link>}</Button>
        <Button  sx={{ my: 1, color: 'white', display: 'block' }}> { 
        // user?.status &&
         user &&<Link id="link" to={"AddBook"} >הוספת ספר</Link>}</Button>
       <Button  sx={{ my:1, color: 'white', display: 'block' }}>{user && <Link id="link" to={"BookDisplay"}>הצגת ספרים </Link>}</Button>
       <Button  sx={{ my: 1, color: 'white', display: 'block' }}>{ 
      //  !user?.status &&
        user &&<Link id="link" to={"Lend"}>השאלת ספרים </Link>}</Button>
       <Button  sx={{ my: 1, color: 'white', display: 'block' }}>{
      //  !user?.status && 
       user &&<Link id="link" to={"ShowMyLends"}> ההשאלות שלי </Link>}</Button>
       
          </Box>
          
        </Toolbar>
      </Container>
    </AppBar>
      
    </>
  )
}

export default Header
