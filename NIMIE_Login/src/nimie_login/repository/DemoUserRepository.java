
package nimie_login.repository;

import java.util.Map;
import nimie_login.model.User;
import nimie_login.service.UserFactory;
import nimie_login.service.UserFactoryConfig;

public class DemoUserRepository implements UserRepository {

    private final UserFactory userFactory;

    private final Map<String, String> passwords = Map.of(
        "pengguna", "user123",
        "admin", "admin123",
        "owner", "owner123"
    );

    public DemoUserRepository() {
        userFactory = UserFactoryConfig.createFactory();
    }

    @Override
    public User login(String username, String password) {

        String correctPassword = passwords.get(username);

        if (correctPassword == null ||
            !correctPassword.equals(password)) {
            return null;
        }

        return userFactory.createUser(username, username);
    }
}
