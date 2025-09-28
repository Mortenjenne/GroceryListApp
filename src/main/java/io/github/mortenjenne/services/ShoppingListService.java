package io.github.mortenjenne.services;

import io.github.mortenjenne.entities.ShoppingList;
import io.github.mortenjenne.exception.DatabaseException;

import java.util.List;

public interface ShoppingListService {
    ShoppingList createShoppingList(ShoppingList list) throws DatabaseException;
    ShoppingList addItemToList(int listId, Long itemId) throws DatabaseException;
    ShoppingList removeItemFromList(int listId, Long itemId) throws DatabaseException;
    ShoppingList getShoppingListById(int id) throws DatabaseException;
    List<ShoppingList> getAllShoppingLists() throws DatabaseException;
}
