package Shoe.example.Garage.Repository;

import Shoe.example.Garage.model.shoeModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface shoeRepo extends JpaRepository<shoeModel, Long> {
    shoeModel findByBrand(String brand);
    
}
