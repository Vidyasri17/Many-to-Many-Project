package controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import entity.Movie;
import service.Operations;

@RestController
@RequestMapping("/movies")
public class MovieController {
    private Operations operations;
    
    public MovieController(Operations operations) {
        this.operations = operations;
    }

    @PostMapping("/add")
    public boolean addMovie(@RequestBody Movie movie) {
        return operations.addMovie(movie);
    }

    @GetMapping("/get/{id}")
    public Movie getMovieById(@PathVariable int id) {
        return operations.getMovieById(id);
    }

    @GetMapping("/getAll")
    public List<Movie> getAllMovies() {
        return operations.getAllMovies();
    }

    @PutMapping("/update/{id}")
    public Movie updateMovieTitle(@PathVariable int id, @RequestBody String newTitle) {
        return operations.updateMovieTitle(id, newTitle);
    }

    @DeleteMapping("/delete/{id}")
    public boolean deleteMovie(@PathVariable int id) {
        return operations.deleteMovie(id);
    }
}
