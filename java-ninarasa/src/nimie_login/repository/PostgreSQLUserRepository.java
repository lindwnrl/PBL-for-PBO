
package nimie_login.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import nimie_login.config.DatabaseConnection;
import nimie_login.model.User;
import nimie_login.Service.UserFactory;
import nimie_login.Service.UserFactoryConfig;

public class PostgreSQLUserRepository implements UserRepository {
    private final UserFactory userFactory =
        UserFactoryConfig.createFactory();

    @Override
    public User login(String username, String password) {

        String sql = "SELECT username, role FROM akun "
                   + "WHERE username = ? "
                   + "AND password_hash = crypt(?, password_hash)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String dbUsername = rs.getString("username");
                    String role = rs.getString("role");

                    return userFactory.createUser(role, dbUsername);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
