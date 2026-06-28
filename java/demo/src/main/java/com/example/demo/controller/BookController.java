package com.example.demo.controller;


import com.example.demo.dto.BookDTO;
import com.example.demo.model.Book;
import com.example.demo.service.Mapper.BookMapper;
import com.example.demo.service.Repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@CrossOrigin

public class BookController {

    private BookRepository bookRepository;
    private BookMapper bookMapper;

    public BookController(BookRepository bookRepository,BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.bookMapper=bookMapper;
    }

    @GetMapping("/getbooks")
    public ResponseEntity<List<BookDTO>> getbooks(){
        try{
            return new ResponseEntity<>(bookMapper.toBookDto( bookRepository.findAll()), HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @GetMapping("/getbookbyid/{id}")
    public ResponseEntity<Book>  getBookById(@PathVariable long id ){
        try{
            Book b=bookRepository .findById(id).orElse(null);
            if(b==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);

            }
            return  new ResponseEntity<>(b,HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);//500

        }


    }
    @PostMapping("/addBook")
    public  ResponseEntity<Book>  createBook(@RequestBody Book b){
        try{

            Book newBook=bookRepository.save(b);
            return new ResponseEntity<>(newBook,HttpStatus.CREATED);//201
        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity <Book> updataBook(@PathVariable long id ,@RequestBody Book b){
        try{

            Book b1 = bookRepository.findById(id).orElse(null);
            if(b1==null)
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            b1.setAuthor(b.getAuthor());
            b1.setCategory(b.getCategory());
            b1.setAummary(b.getAummary());
            b1.setTitle(b.getTitle());
            b1.setId(b.getId());
            b1.setCommentList(b.getCommentList());
            b1.setLendList(b.getLendList());
            b1.setImage(b.getImage());
            b1.setPageCount(b.getPageCount());

            bookRepository.save(b1);
            return new ResponseEntity<>(HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteBook(@PathVariable long id){
        try{
            bookRepository.deleteById(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        }  catch (Exception e){
            //שגיאה 500
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
