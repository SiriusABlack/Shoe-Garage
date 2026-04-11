package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity 
@Table(name = "logistic")
@Data

public class logistic {
     @Id 
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long courriersId;

     private String transport_model;
     private String from_address;
     private String to_address;
     private String status;
     private LocalDate delivery_date;
     private Long product_id;


}

