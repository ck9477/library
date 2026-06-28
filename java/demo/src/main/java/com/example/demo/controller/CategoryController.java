package com.example.demo.controller;

import com.example.demo.model.Category;
import com.example.demo.service.Mapper.CategoryMapper;
import com.example.demo.service.Repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@CrossOrigin
public class CategoryController {
    private CategoryRepository categoryRepository;
    private CategoryMapper categoryMapper;

    public CategoryController(CategoryRepository categoryRepository,CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper=categoryMapper;
    }

    @GetMapping("/getcategorys")


    public ResponseEntity<List<Category>> getcategory(){
        try{
            return new ResponseEntity<>(categoryRepository.findAll(), HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @GetMapping("/getcategory/{id}")
    public ResponseEntity<Category>  getcategorybyid(@PathVariable long id ){
        try{
            Category c=categoryRepository .findById(id).orElse(null);
            if(c==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return  new ResponseEntity<>(c,HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);//500

        }


    }
    @PostMapping("/addcategory")
    public  ResponseEntity<Category>  addCategory(@RequestBody Category c){
        try{

            Category newCategory=categoryRepository.save(c);
            return new ResponseEntity<>(newCategory,HttpStatus.CREATED);
        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @PutMapping("/update/{id}")
    public ResponseEntity <Category> updataCategory(@PathVariable long id ,@RequestBody Category c){
        try{

            Category c1 = categoryRepository.findById(id).orElse(null);
            if(c1==null)
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            c1.setId(c.getId());
            c1.setColor(c.getColor());
            c1.setName(c.getName());
            c1.setDescription(c.getDescription());
            c1.setBookList(c.getBookList());


            categoryRepository.save(c1);
            return new ResponseEntity<>(HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteCategory(@PathVariable long id){
        try{
            categoryRepository.deleteById(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        }  catch (Exception e){
            //שגיאה 500
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
