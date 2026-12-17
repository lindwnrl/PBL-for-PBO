
package nimie_login;

import java.util.Scanner;
import nimie_login.model.User;
import nimie_login.repository.UserRepository;
import nimie_login.repository.PostgreSQLUserRepository;
import nimie_login.Service.LoginService;

public class NIMIE_Login {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UserRepository repository = new PostgreSQLUserRepository();
        LoginService loginService = new LoginService(repository);

        System.out.println("=== LOGIN NIMIE ===");

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        User user = loginService.login(username, password);

        if (user != null) {
            System.out.println("\nLogin berhasil!");
            System.out.println("Username: " + user.getUsername());
            System.out.println("Role: " + user.getRole());
            System.out.println(user.getDashboard());
        } else {
            System.out.println("\nUsername atau password salah!");
        }

        input.close();
    }
}
