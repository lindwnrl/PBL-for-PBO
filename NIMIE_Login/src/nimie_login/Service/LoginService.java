
package nimie_login.service;

import nimie_login.model.User;
import nimie_login.repository.UserRepository;

public class LoginService {

    private final UserRepository userRepository;

    public LoginService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) {
        return userRepository.login(username, password);
    }
}
