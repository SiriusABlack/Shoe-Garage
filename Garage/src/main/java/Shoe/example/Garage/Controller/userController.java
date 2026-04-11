package Shoe.example.Garage.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// import Shoe.example.Garage.model.shoeModel;
//import Shoe.example.Garage.Repository.userRepo;
import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.service.userService;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class userController {

    @Autowired
    private userService userService;

    @GetMapping("/all")
    public List<userModel> getAll() {
        return userService.getAllUsers();
    }

    @PostMapping("/register")
    public String  registerUser(@RequestBody userModel user) {
         userService.register(user);
         return "User registered successfully";
    }

    @PostMapping("/login")
    public userModel login(@RequestParam String email, @RequestParam String password) {
        return userService.login(email, password);
    }

     @PutMapping("/update/{id}")
    public userModel update(@PathVariable Long id, @RequestBody userModel user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User with ID" + id + "deleted Sucessfully.";
    }
}