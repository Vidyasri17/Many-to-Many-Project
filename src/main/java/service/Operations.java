package service;

import java.util.List;

import org.springframework.stereotype.Service;

import entity.Movie;
import entity.User;
import repository.MovieRepository;
import repository.UserRepository;

@Service
public class Operations {
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;
    
    public Operations(MovieRepository movieRepository, UserRepository userRepository) {
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
    }

    public boolean addUser(User user) {
        if (userRepository.existsById(user.getUserId())) {
            return false; // User already exists
        }
        userRepository.save(user);
        return true; // User added successfully
    }

    public User getUserById(int userId) {
        return userRepository.findById(userId).orElse(null); // Return user or null if not found
    }   

    public List<User> getAllUsers() {
        return userRepository.findAll(); // Return list of all users
    }

    public User updateName(int userId, String newName) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return null; // User not found
        }
        user.setUserName(newName);
        return userRepository.save(user); // Update and return the user
    }

    public boolean deleteUser(int userId) {
        if (!userRepository.existsById(userId)) {
            return false; // User does not exist
        }
        userRepository.deleteById(userId);
        return true; // User deleted successfully
    }

    public boolean addMovie(Movie movie) {
        if (movieRepository.existsById(movie.getMovieId())) {
            return false; // Movie already exists
        }
        movieRepository.save(movie);
        return true; // Movie added successfully
    }

    public Movie getMovieById(int movieId) {
        return movieRepository.findById(movieId).orElse(null); // Return movie or null if not found
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll(); // Return list of all movies
    }

    public Movie updateMovieTitle(int movieId, String newTitle) {
        Movie movie = movieRepository.findById(movieId).orElse(null);
        if (movie == null) {
            return null; // Movie not found
        }
        movie.setTitle(newTitle);
        return movieRepository.save(movie); // Update and return the movie
    }

    public boolean deleteMovie(int movieId) {
        if (!movieRepository.existsById(movieId)) {
            return false; // Movie does not exist
        }
        movieRepository.deleteById(movieId);
        return true; // Movie deleted successfully
    }
}
