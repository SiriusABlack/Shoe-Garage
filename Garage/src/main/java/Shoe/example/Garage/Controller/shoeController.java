package Shoe.example.Garage.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import Shoe.example.Garage.Repository.shoeRepo;
import Shoe.example.Garage.model.shoeModel;
import Shoe.example.Garage.service.shoeService;

import java.util.*;

@RestController
@RequestMapping("api/shoes")
    
public class shoeController {
    
    @Autowired
    private shoeRepo shoeRepo;
    @Autowired
    private shoeService shoeService;
   
    @GetMapping("/all") 
     public List<shoeModel> getAll() {
       return shoeService.getAllShoes();
     }

    @PostMapping("/add")
    public ResponseEntity<String>addShoe(@RequestBody shoeModel shoe) {
        shoeRepo.save(shoe);
        return ResponseEntity.ok("shoe added to the garage!");
    }
    
    @PutMapping("/update/{id}")
    public shoeModel update(@PathVariable Long id, @RequestBody shoeModel shoe) {
        return shoeService.updateShoe(id, shoe);
    }

    

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        shoeService.deleteShoe(id);
        return "Shoe with ID" + id + "deleted Sucessfully.";
    }
}
