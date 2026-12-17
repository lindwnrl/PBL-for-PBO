
package nimie_login.service;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import nimie_login.model.User;

public class UserFactory {

    private final Map<String, Function<String, User>> userCreators
            = new HashMap<>();

    public void registerRole(
            String role,
            Function<String, User> creator) {
        userCreators.put(role, creator);
    }

    public User createUser(String role, String username) {
        Function<String, User> creator = userCreators.get(role);

        if (creator == null) {
            return null;
        }

        return creator.apply(username);
    }
}
