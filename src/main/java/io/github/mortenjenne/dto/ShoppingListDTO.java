package io.github.mortenjenne.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ShoppingListDTO {
    private int id;
    private String name;
}
