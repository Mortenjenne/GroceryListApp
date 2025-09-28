package io.github.mortenjenne.persistence;

import io.github.mortenjenne.entities.Item;
import io.github.mortenjenne.exception.DatabaseException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemMapper {
    private ConnectionPool connectionPool;

    public ItemMapper(ConnectionPool connectionPool){
        this.connectionPool = connectionPool;
    }

    public Item getItemById(int itemId) throws DatabaseException {
        String sql = "SELECT item_id, name, bought FROM item WHERE item_id = ?";

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, itemId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Item(
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getBoolean("bought")
                );
            }
        } catch (SQLException e) {
            throw new DatabaseException("Couldn't get item", e);
        }
        return null;
    }

    public Item addItem(Item item, int listId) throws DatabaseException {
        String sql = "INSERT INTO item (name, bought, list_id) VALUES (?, ?, ?)";

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, item.getName());
            ps.setBoolean(2, item.isBought());
            ps.setInt(3, listId);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected == 1) {
                try (ResultSet idResultset = ps.getGeneratedKeys()) {
                    if (idResultset.next()) {
                        int itemId = idResultset.getInt(1);
                        item.setId(itemId);
                    }
                }
            } else {
                item = null;
            }

        } catch (SQLException e) {
            throw new DatabaseException("Couldn't insert into items: " + e.getMessage(), e);
        }
        return item;
    }

    public List<Item> getItemsByListId(int listId) throws DatabaseException {
        List<Item> items = new ArrayList<>();

        String sql = "SELECT item_id, name, bought FROM item WHERE list_id = ?";

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, listId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("item_id");
                String name = rs.getString("name");
                boolean bought = rs.getBoolean("bought");

                items.add(new Item(id, name, bought));
            }

        } catch (SQLException e) {
            throw new DatabaseException("Kunne ikke hente items for listen " + listId, e);
        }
        return items;
    }

    public boolean updateItem(Item item) throws DatabaseException {
        String sql = "UPDATE item SET name = ?, bought = ? WHERE id = ?";
        boolean result = false;

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, item.getName());
            ps.setBoolean(2, item.isBought());
            ps.setInt(3, item.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 1){
                result = true;
            }
        } catch (SQLException e) {
            throw  new DatabaseException("Couldn't update item" + e.getMessage());
        }
        return result;
    }

    public boolean updateBought(Item item) throws DatabaseException {
        String sql = "UPDATE item SET bought = ? WHERE id = ?";
        boolean result = false;

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setBoolean(1, item.isBought());
            ps.setInt(2, item.getId());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected == 1){
                result = true;
            }
        } catch (SQLException e) {
            throw  new DatabaseException("Couldn't update item" + e.getMessage());
        }
        return result;
    }

}
