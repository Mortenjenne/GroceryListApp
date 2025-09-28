package io.github.mortenjenne.services;

import io.github.mortenjenne.entities.Item;
import io.github.mortenjenne.exception.DatabaseException;

import java.util.List;

public interface ItemService {
        Item createItem(Item item, int listId) throws DatabaseException;
        boolean updateItem(Item item) throws DatabaseException;
        boolean toggleItemBought(int itemId) throws DatabaseException;
        List<Item> getItemByListId(int listId) throws DatabaseException;
    }

