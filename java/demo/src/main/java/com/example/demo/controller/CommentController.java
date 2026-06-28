package com.example.demo.controller;

import com.example.demo.dto.CommentDTO;
import com.example.demo.model.Comment;
import com.example.demo.service.Mapper.CommentMapper;
import com.example.demo.service.Repository.CommentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comment")
@CrossOrigin
public class CommentController {
    private CommentRepository commentRepository;
    private CommentMapper commentMapper;

    public CommentController(CommentRepository commentRepository,CommentMapper commentMapper) {
        this.commentRepository = commentRepository;
        this.commentMapper=commentMapper;
    }

    @GetMapping("/getcomments")


    public ResponseEntity<List<Comment>> getComments(){
        try{
            return new ResponseEntity<>(commentRepository.findAll(), HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @GetMapping("/getcomment/{id}")
    public ResponseEntity<Comment>  getComment(@PathVariable long id ){
        try{
            Comment c=commentRepository .findById(id).orElse(null);
            if(c==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return  new ResponseEntity<>(c,HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);//500

        }


    }
    @PostMapping("/addcomment")
    public  ResponseEntity<Comment>  addComment(@RequestBody Comment c){
        try{

            Comment newComment=commentRepository.save(c);
            return new ResponseEntity<>(newComment,HttpStatus.CREATED);
        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity <CommentDTO> updataComment(@PathVariable long id ,@RequestBody Comment c){
        try{

            Comment c1 = commentRepository.findById(id).orElse(null);
            if(c1==null)
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   c1.setBook(c.getBook());

   c1.setDate(c.getDate());
  c1.setId(c.getId());
  c1.setUsers(c.getUsers());
    c1.setContent(c.getContent());


            commentRepository.save(c1);
            return new ResponseEntity<>(HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteComment(@PathVariable long id){
        try{
            commentRepository.deleteById(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        }  catch (Exception e){

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/getcommentbybookid/{bookId}")
      public  ResponseEntity<List<CommentDTO>> findCommentByBookID (@PathVariable Long bookId){
        try{
            List<Comment> c=commentRepository.findCommentByBookId(bookId);
            if(c==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return  new ResponseEntity<>(commentMapper.toDtos(c),HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);//500

        }

    }
}
