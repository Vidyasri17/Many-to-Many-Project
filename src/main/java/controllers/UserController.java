package controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.User;
import service.Operations;

@RestController
@RequestMapping("/users")
public class UserController {
    private final Operations operations;
    
    public UserController(Operations operations) {
        this.operations = operations;
    }

    @PostMapping("/add")
    public boolean createUser(User user) {
        return operations.addUser(user);
    }

    @GetMapping("/get/{id}")
    public User getUserById(@PathVariable int id) {
        return operations.getUserById(id);
    }

    @GetMapping("/getAll")
    public Iterable<User> getAllUsers() {
        return operations.getAllUsers();
    }

    @PutMapping("/update/{id}")
    public User updateUser(@PathVariable int id, String newName) {
        return operations.updateName(id, newName);
    }

    @DeleteMapping("/delete/{id}")
    public boolean deleteUser(@PathVariable int id) {
        return operations.deleteUser(id);
    }
}
