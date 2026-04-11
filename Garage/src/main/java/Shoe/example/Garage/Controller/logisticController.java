package Shoe.example.Garage.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import Shoe.example.Garage.model.logistic;
import Shoe.example.Garage.Repository.logisticRepo;


@RestController
@RequestMapping("/api/logistic")


public class logisticController {
    @Autowired 
    private logisticRepo logisticRepo;
    @GetMapping("/available") 
    public String test() {
        return "the logistic api is working properly send request through postman";
    }
    
        @PostMapping("/add")
    public ResponseEntity<String>addlogistic(@RequestBody logistic transport_model) {
        logisticRepo.save(transport_model);
        return ResponseEntity.ok("Transport is added to the logistic");
    }
    
}
