package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "shoes")
@Data

public class shoeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long product_id;
    
    private String brand;
    private String size;
    private String colour;
    private String model_name;
    private double price;
    
    
    //lombok automates getters and setters for the shoe entities

   
    
}
