package chatserver;

import java.sql.*;

public class UserDAO {

    public static boolean login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next(); // có dữ liệu → đúng

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
