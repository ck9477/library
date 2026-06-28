package com.example.demo.controller;

import com.example.demo.dto.LendDTO;
import com.example.demo.model.Lend;
import com.example.demo.service.Mapper.LendMapper;
import com.example.demo.service.Repository.LendRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lend")
@CrossOrigin
public class LendController {
    private LendRepository lendRepository;
    private LendMapper lendMapper;
    public LendController(LendRepository lendRepository,LendMapper lendMapper) {
        this.lendRepository = lendRepository;
        this.lendMapper=lendMapper;
    }

    @GetMapping("/getlends")
    public ResponseEntity<List<Lend>> getlends(){
        try{
            return new ResponseEntity<>(lendRepository.findAll(), HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }
    @GetMapping("/getlendbyid/{id}")
    public ResponseEntity<Lend>  getlendbyid(@PathVariable long id ){
        try{
            Lend l=lendRepository .findById(id).orElse(null);
            if(l==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return  new ResponseEntity<>(l,HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);//500

        }


    }
    @GetMapping("/getlendbyuserId/{id}")
    public ResponseEntity<List<LendDTO> > getLendbyuserId(@PathVariable long id ){
        try{
            List<LendDTO> l=lendMapper.LendToDTO(lendRepository.getLendByUsersId(id));
            if(l==null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
            return  new ResponseEntity<>(l,HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>( HttpStatus.INTERNAL_SERVER_ERROR);//500

        }


    }

@PostMapping("/addLend")
public ResponseEntity<LendDTO> createLend(@RequestBody Lend l) {
    try{
        LendDTO newLend=lendMapper.todo(lendRepository.save(l));
        return new ResponseEntity<>(newLend, HttpStatus.CREATED);
    }
    catch(Exception e){
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

    }


}
    @PutMapping("/update/{id}")
    public ResponseEntity <Lend> updataLend(@PathVariable long id ,@RequestBody Lend l){
        try{

            Lend l1 = lendRepository.findById(id).orElse(null);
            if(l1==null)
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
           l1.setBook(l1.getBook());
           l1.setId(l1.getId());
           l1.setLendingdate(l1.getLendingdate());
           l1.setUsers(l1.getUsers());
           l1.setReturnDate(l1.getReturnDate());

            lendRepository.save(l1);
            return new ResponseEntity<>(HttpStatus.OK);

        }
        catch(Exception e ){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteLend(@PathVariable long id){
        try{
            lendRepository.deleteById(id);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        }  catch (Exception e){
            //שגיאה 500
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
