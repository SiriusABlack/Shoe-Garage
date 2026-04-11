
package Shoe.example.Garage.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import Shoe.example.Garage.model.userModel;
import Shoe.example.Garage.Repository.userRepo;
import java.util.*;

@Service
public class userService {

    @Autowired
    private userRepo userRepository;

    public List<userModel> getAllUsers() {
        return userRepository.findAll();
    }

    public userModel register(userModel user) {
        return userRepository.save(user);
    }

    public userModel login(String email, String password) {
        userModel user = userRepository.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public userModel updateUser(Long id, userModel updatedUser) {
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());

            user.setEmail(updatedUser.getEmail());

            user.setPassword(updatedUser.getPassword());

            user.setAddress(updatedUser.getAddress());

            return userRepository.save(user);
        }).orElse(null);
    }
}