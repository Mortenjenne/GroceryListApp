package io.github.mortenjenne.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Data
public class ShoppingList {
    private int id;
    private String title;
    private List<Item> shoppingList = new ArrayList<>();


    public void addItem(Item item) {
        if(item != null){
            shoppingList.add(item);
        }
    }

    public void removeItem(int id){
        shoppingList.removeIf(item -> item.getId() == id);
    }

}
