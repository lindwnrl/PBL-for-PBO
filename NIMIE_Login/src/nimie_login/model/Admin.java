
package nimie_login.model;

public class Admin extends User {

    public Admin(String username) {
        super(username);
    }

    @Override
    public String getRole() {
        return "admin";
    }

    @Override
    public String getDashboard() {
        return "Dashboard Admin";
    }
}
