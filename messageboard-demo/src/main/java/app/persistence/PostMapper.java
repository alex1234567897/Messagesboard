package app.persistence;

import app.entities.Post;
import java.sql.*;

public class PostMapper {

    public static Post findPost(Connection conn, int postId) {
        String sql = "SELECT id, text, image FROM posts WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, postId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String text = rs.getString("text");
                    String image = rs.getString("image");
                    return new Post(id, text, image);
                } else {
                    return null; // ingen post fundet med dette ID
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Fejl ved hentning af post", e);
        }
    }

    public static void createPost(Connection conn, String text, String image) {

        String sql = "INSERT INTO posts (text, image) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, text);
            ps.setString(2, image);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Could not create post", e);
        }
    }
}
