package Shoe.example.Garage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Shoe.example.Garage.model.shoeModel;
import Shoe.example.Garage.Repository.shoeRepo;

import java.util.*;


@Service
public class shoeService {
    @Autowired
    private shoeRepo shoeRepo;
    
    public List<shoeModel> getAllShoes() {
        return shoeRepo.findAll();
    }

    public shoeModel updateShoe(Long id, shoeModel updatedShoe) {
        return shoeRepo.findById(id).map(shoe -> {
            shoe.setBrand(updatedShoe.getBrand());

            shoe.setModel_name(updatedShoe.getModel_name());

            shoe.setSize(updatedShoe.getSize());

            shoe.setPrice(updatedShoe.getPrice());

            shoe.setColour(updatedShoe.getColour());

            return shoeRepo.save(shoe);
        }).orElse(null);
    }

    public void deleteShoe(Long id) {
        shoeRepo.deleteById(id);
    }
}
