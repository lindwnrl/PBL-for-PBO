
package nimie_login.model;

public abstract class User {

    private final String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public abstract String getRole();

    public abstract String getDashboard();
}
