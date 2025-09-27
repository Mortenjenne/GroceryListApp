package io.github.mortenjenne;

import io.github.mortenjenne.config.SessionConfig;
import io.github.mortenjenne.config.ThymeleafConfig;
import io.github.mortenjenne.entities.User;
import io.github.mortenjenne.exception.DatabaseException;
import io.github.mortenjenne.persistence.ConnectionPool;
import io.github.mortenjenne.persistence.Database;
import io.github.mortenjenne.persistence.UserMapper;
import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinThymeleaf;

import java.sql.SQLException;
import java.util.logging.Logger;



public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    private static final String USER = "postgres";
    private static final String PASSWORD = "postgres";
    private static final String URL = "jdbc:postgresql://localhost:5432/%s?currentSchema=public";
    private static final String DB = "shoppingApp";

    private static final ConnectionPool connectionPool = ConnectionPool.getInstance(USER, PASSWORD, URL, DB);

    public static void main(String[] args) throws SQLException {
        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("/public");
            config.jetty.modifyServletContextHandler(handler -> handler.setSessionHandler(SessionConfig.sessionConfig()));
            config.fileRenderer(new JavalinThymeleaf(ThymeleafConfig.templateEngine()));
        }).start(7000);


        UserMapper userMapper = new UserMapper(connectionPool);

        app.get("/", ctx -> ctx.render("index.html"));

        app.get("/test-user/", ctx -> {
            try {
                User user = userMapper.getUserById(1);
                System.out.println("User object: " + user); // Debug linje
                if (user != null) {
                    System.out.println("User email: " + user.getEmail()); // Debug linje
                }
                ctx.attribute("user", user);
                ctx.attribute("pageTitle", "Bruger fra Database");
                ctx.render("test-user.html");
            } catch (DatabaseException e) {
                System.out.println("Database fejl: " + e.getMessage());
                e.printStackTrace();
            }
        });


    }
}