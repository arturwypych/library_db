package pl.edu.wszib.library.authentication;

import pl.edu.wszib.library.database.IUserRepository;
import pl.edu.wszib.library.model.User;

public interface IAuthenticator {
    public boolean authenticate(String username, String password);

    IUserRepository getUserRepository();
}
