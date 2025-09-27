package io.github.mortenjenne.persistence;

import io.github.mortenjenne.dto.ShoppingListDTO;
import io.github.mortenjenne.entities.ShoppingList;
import io.github.mortenjenne.exception.DatabaseException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShoppingListMapper {
    private ConnectionPool connectionPool;

    public ShoppingListMapper(ConnectionPool connectionPool){
        this.connectionPool = this.connectionPool;
    }

    public ShoppingList getShoppingListById(int listId) throws DatabaseException {
        ShoppingList shoppingList = null;

        String sql = "SELECT list_id, name FROM shoppinglist WHERE list_id = ?";

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, listId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int id = rs.getInt("list_id");
                String name = rs.getString("name");
                shoppingList = new ShoppingList(id, name, new ArrayList<>());
            }

        } catch (SQLException e) {
            throw new DatabaseException("Kunne ikke hente shoppinglisten med id " + listId, e);
        }

        return shoppingList;
    }


    public ShoppingList addShoppingList(String name, int user_id) throws DatabaseException, SQLException {
        String sql = "INSERT INTO shoppinglist (name,user_id) VALUES (?,?)";
        int listId = 0;
        boolean result = false;
        ShoppingList shoppingList;
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)){

            ps.setString(1,name);
            ps.setInt(2,user_id);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 1){
                result = true;
            }
            ResultSet idResultset = ps.getGeneratedKeys();
            if (idResultset.next()){
                listId = idResultset.getInt(1);
                shoppingList = new ShoppingList(listId,name,new ArrayList<>());
            } else {
                shoppingList = null;
            }

        }catch (SQLException e){
            throw new DatabaseException("Couldn't insert into database");
        }
        return shoppingList;
    }

    public boolean shoppingList(int list_id) throws DatabaseException {
        boolean result = false;
        String sql = "delete from shoppinglist where list_id = ?";
        try (Connection connection = connectionPool.getConnection()) {
            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, list_id);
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

    public List<ShoppingListDTO> getUserShoppingListByUserId(int userId) throws DatabaseException {
        List<ShoppingListDTO> lists = new ArrayList<>();

        String sql = "SELECT list_id, name FROM shoppinglist WHERE user_id = ?";

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("list_id");
                String name = rs.getString("name");

                lists.add(new ShoppingListDTO(id, name));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Kunne ikke hente shoppinglister for bruger " + userId, e);
        }

        return lists;
    }
}
