package pl.edu.wszib.library.model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class User {
    private int id;
    private String login;
    private String password;
    private String role;

    // Konstruktor używany przez GUI do logowania
    public User(String login, String password) {
        this.login = login;
        this.password = password;
    }
}
