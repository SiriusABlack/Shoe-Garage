
package Shoe.example.Garage.model;

import jakarta.persistence.*;
import lombok.*;

@Entity 
@Table(name = "user_model")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class userModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;

    private String name;
    private String email;
    private String password;
    private String address;
}