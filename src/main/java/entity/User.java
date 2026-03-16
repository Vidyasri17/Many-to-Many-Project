package entity;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "users")
public class User {
    @Id
    private int userId;
    @Column(nullable = false)
    private String userName;
    @Column(nullable = false, unique = true)
    private String email;
    @OneToMany(mappedBy = "users")
    private List<Movie> favMovies;
    public User() {
    }
    public User(int userId, String userName, String email) {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public List<Movie> getFavMovies() {
        return favMovies;
    }
    public void setFavMovies(List<Movie> favMovies) {
        this.favMovies = favMovies;
    }
    public String toString() {
        return "User [userId=" + userId + ", userName=" + userName + ", email=" + email + ", favMovies=" + favMovies + "]";
    }
}
