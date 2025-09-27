package io.github.mortenjenne.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Item {
    private int id;
    private String name;
    private boolean bought;


public Item(int id, String name){
    this.id = id;
    this.name = name;
}

public void toggleBought(){
    this.bought = true;
}
}