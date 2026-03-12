package app.controllers;

import app.entities.Post;
import app.persistence.ConnectionPool;
import app.persistence.PostMapper;
import io.javalin.Javalin;
import io.javalin.http.Context;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class PostController {

    public static void addRoutes(Javalin app, ConnectionPool connectionPool) {
        app.get("/posts/{id}", ctx -> findPost(ctx, connectionPool));
        app.get("/opretpost", ctx -> ctx.render("registerpost.html"));

        app.post("/opretpost", ctx -> createPost(ctx, connectionPool));
    }

    public static void findPost(Context ctx, ConnectionPool connectionPool) {
        int id = Integer.parseInt(ctx.pathParam("id"));
        Post foundPost = null;

        try (Connection conn = connectionPool.getConnection()) {
            // Kald til databasen for at hente posten med det givne id
            foundPost = PostMapper.findPost(conn, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        ctx.attribute("post", foundPost);
        ctx.render("post-details.html");
    }

    public static void createPost(Context ctx, ConnectionPool connectionPool) {

        String text = ctx.formParam("text");
        String image = ctx.formParam("image");

        try (Connection conn = connectionPool.getConnection()) {

            PostMapper.createPost(conn, text, image);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        ctx.attribute("msg", "Post oprettet!");
        ctx.render("registerpost.html");
    }

}
