
package nimie_login.model;

public class Owner extends User {

    public Owner(String username) {
        super(username);
    }

    @Override
    public String getRole() {
        return "owner";
    }

    @Override
    public String getDashboard() {
        return "Dashboard Owner";
    }
}
