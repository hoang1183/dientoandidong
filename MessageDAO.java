package chatserver;

import java.sql.*;
import java.util.*;

public class MessageDAO {

    public static void saveMessage(String sender, String content) {
        String sql = "INSERT INTO messages(sender, content) VALUES (?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, sender);
            ps.setString(2, content);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Message> getAllMessages() {
        List<Message> list = new ArrayList<>();
        String sql = "SELECT sender, content FROM messages ORDER BY id";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Message(
                        rs.getString("sender"),
                        rs.getString("content")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
