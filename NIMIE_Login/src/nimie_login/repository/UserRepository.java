
package nimie_login.repository;

import nimie_login.model.User;

public interface UserRepository {
    User login(String username, String password);
}
