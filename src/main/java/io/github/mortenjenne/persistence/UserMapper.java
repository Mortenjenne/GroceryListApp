package io.github.mortenjenne.persistence;

import io.github.mortenjenne.exception.DatabaseException;
import io.github.mortenjenne.entities.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserMapper {

        private ConnectionPool connectionPool;

        public UserMapper(ConnectionPool connectionPool) {
            this.connectionPool = connectionPool;
        }

    public User getUserById(int userId) throws DatabaseException {
        User user = null;
        String sql = "SELECT user_id, firstname, lastname, password, email, phone FROM account WHERE user_id = ?";  // account i stedet for users

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("user_id");
                String firstName = rs.getString("firstname");
                String lastName = rs.getString("lastname");
                String password = rs.getString("password");
                String email = rs.getString("email");
                String phone = rs.getString("phone");

                // Ret rækkefølgen til at matche User constructor:
                user = new User(id, firstName, lastName, password, phone, email);
            }

        } catch (SQLException e) {
            throw new DatabaseException("Fejl ved hentning af bruger med id " + userId + ": " + e.getMessage(), e);
        }

        return user;
    }

        public boolean deleteMember(int user_id) throws DatabaseException {
            boolean result = false;
            String sql = "delete from account where user_id = ?";
            try (Connection connection = connectionPool.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(sql)) {
                    ps.setInt(1, user_id);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected == 1){
                        result = true;
                    }
                } catch (SQLException e) {
                    throw new DatabaseException("Fejl ved hentning af alle medlemmer: " + e.getMessage(), e);
                }
            } catch (SQLException e) {
                throw new DatabaseException("Kunne ikke oprette forbindelse til databasen: " + e.getMessage(), e);
            }
            return result;
        }

        public User createUser(String firstName, String lastName, String password, String phoneNumber, String email) throws DatabaseException {
            boolean result = false;
            int newId = 0;
            User user = null;
            String sql = "insert into member (firstname, lastname, password, email, phone) values (?,?,?,?,?)";
            try (Connection connection = connectionPool.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS )) {
                    ps.setString(1, firstName);
                    ps.setString(2, lastName);
                    ps.setString(3, password);
                    ps.setString(4, email);
                    ps.setString(5, phoneNumber);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected == 1){
                        result = true;
                    }
                    ResultSet idResultset = ps.getGeneratedKeys();
                    if (idResultset.next()){
                        newId = idResultset.getInt(1);
                        user = new User(newId,firstName,lastName,password,phoneNumber,email);
                    }

                } catch (SQLException e) {
                    throw new DatabaseException("Fejl ved hentning af alle medlemmer: " + e.getMessage(), e);
                }
            } catch (SQLException e) {
                throw new DatabaseException("Kunne ikke oprette forbindelse til databasen: " + e.getMessage(), e);
            }
            return user;
        }

        public boolean updateUser(User user) throws DatabaseException {
            boolean result = false;
            String sql =    "update account " +
                            "set firstname = ?, lastname = ?, password = ?, email = ?, phone = ? " +
                            "where user_id = ?";
            try (Connection connection = connectionPool.getConnection()) {
                try (PreparedStatement ps = connection.prepareStatement(sql)) {
                    ps.setString(1, user.getFirstname());
                    ps.setString(2, user.getLastname());
                    ps.setString(3, user.getPassword());
                    ps.setString(4, user.getEmail());
                    ps.setString(5, user.getPhoneNumber());
                    ps.setInt(6, user.getId());
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected == 1){
                        result = true;
                    }
                } catch (SQLException e) {
                    throw new DatabaseException("Fejl ved hentning af alle medlemmer: " + e.getMessage(), e);
                }
            } catch (SQLException e) {
                throw new DatabaseException("Kunne ikke oprette forbindelse til databasen: " + e.getMessage(), e);
            }
            return result;
        }



     public boolean emailExists(String email) throws DatabaseException {
            boolean result = false;
            String sql = "SELECT FROM account WHERE email = ?";
            try(Connection connection = connectionPool.getConnection();
            PreparedStatement ps = connection.prepareStatement(sql)){

                int rowsAffected = ps.executeUpdate();
                if (rowsAffected == 1){
                    result = true;
                }
            }catch (SQLException e){
                throw new DatabaseException("Fejl ved hentning af email");
            }
            return result;
    }
}
