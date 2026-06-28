package com.example.demo.controller;

import com.example.demo.model.Users;
import com.example.demo.service.Mapper.UsersMapper;
import com.example.demo.service.Repository.UsersRepository;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UsersController {
    private UsersRepository usersRepository;
    private UsersMapper usersMapper;

    public UsersController(UsersRepository usersRepository,UsersMapper usersMapper) {
        this.usersRepository = usersRepository;
        this.usersMapper=usersMapper;
    }

    @GetMapping("/getusers")


    public ResponseEntity<List<Users>> getusers(){
        try{
            return new ResponseEntity<>(usersRepository.findAll(), HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }


    @GetMapping("/getuserbyid/{id}")
    public ResponseEntity<Users>  getuserbyid(@PathVariable long id ){
        try{
            Users u=usersRepository .findById(id).orElse(null);
            if(u==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return  new ResponseEntity<>(u,HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);//500

        }


    }

@PostMapping("/getUserByPassword")
public ResponseEntity<Users> getUserByPassword(@RequestBody Users x) {
    try{
        Users u=usersRepository.getUserByPassword(x.getPassword(),x.getUserName());
        if(u==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(u, HttpStatus.OK);
    }
    catch(Exception e){
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
    @PostMapping("/addUser")
    public  ResponseEntity<Users>  createUser(@RequestBody Users u){
        try{

            Users newUser=usersRepository.save(u);
            return new ResponseEntity<>(newUser,HttpStatus.CREATED);//201
        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity <Users> updataUser(@PathVariable long id ,@RequestBody Users u) {
        try {

            Users u1 = usersRepository.findById(id).orElse(null);
            if (u1 == null)
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            u1.setId(u1.getId());
            u1.setCommentList(u.getCommentList());
            u1.setUserName(u1.getUserName());
            u1.setMail(u1.getMail());
            u1.setPassword(u1.getPassword());
            u1.setFirstName(u1.getFirstName());
            u1.setLastName(u1.getLastName());
            u1.setLendList(u1.getLendList());
            u1.setTz(u1.getTz());
            u1.setPhoneNumber(u1.getPhoneNumber());
            u1.setStatus(u1.getStatus());


            usersRepository.save(u1);
            return new ResponseEntity<>(HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @DeleteMapping("/delete/{id}")
        public ResponseEntity deleteUser(@PathVariable long id){
        try{
            usersRepository.deleteById(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        }  catch (Exception e){
            //שגיאה 500
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


}




