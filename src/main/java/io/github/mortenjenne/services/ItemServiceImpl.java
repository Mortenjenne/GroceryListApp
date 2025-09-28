package io.github.mortenjenne.services;

import io.github.mortenjenne.entities.Item;
import io.github.mortenjenne.entities.ShoppingList;
import io.github.mortenjenne.exception.DatabaseException;
import io.github.mortenjenne.persistence.ItemMapper;
import io.github.mortenjenne.persistence.ShoppingListMapper;

import java.util.List;

public class ItemServiceImpl implements ItemService{
    private final ItemMapper itemMapper;
    private final ShoppingListMapper shoppingListMapper;

    public ItemServiceImpl(ItemMapper itemMapper, ShoppingListMapper shoppingListMapper) {
        this.itemMapper = itemMapper;
        this.shoppingListMapper = shoppingListMapper;
    }

    @Override
    public Item createItem(Item item, int listId) throws DatabaseException {
        validateItem(item);
        validateListId(listId);

            ShoppingList shoppingList = shoppingListMapper.getShoppingListById(listId);
            if(shoppingList == null){
                throw new DatabaseException("Shopping list not found");
            }
            return itemMapper.addItem(item,shoppingList.getId());
    }

    @Override
    public boolean updateItem(Item item) throws DatabaseException {
        return itemMapper.updateItem(item);
    }

    @Override
    public boolean toggleItemBought(int itemId) throws DatabaseException {
        Item item = itemMapper.getItemById(itemId);

        if(item == null){
            throw new DatabaseException(("Item not found"));
        }
        item.setBought(true);
        return itemMapper.updateBought(item);
    }

    @Override
    public List<Item> getItemByListId(int listId) throws DatabaseException {
        validateListId(listId);

        return itemMapper.getItemsByListId(listId);
    }

    private void validateItem(Item item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (item.getName() == null || item.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be null or empty");
        }

        if (item.getName().length() > 255) {
            throw new IllegalArgumentException("Item name too long");
        }
    }

    private void validateListId(int listId) {
        if (listId <= 0) {
            throw new IllegalArgumentException("List ID must be positive");
        }
    }

}
