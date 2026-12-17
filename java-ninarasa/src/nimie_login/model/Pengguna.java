
package nimie_login.model;

public class Pengguna extends User {

    public Pengguna(String username) {
        super(username);
    }

    @Override
    public String getRole() {
        return "pengguna";
    }

    @Override
    public String getDashboard() {
        return "Dashboard Pengguna";
    }
}
