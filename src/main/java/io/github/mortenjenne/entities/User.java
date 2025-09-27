package io.github.mortenjenne.entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class User {
    private int id;
    private String firstname;
    private String lastname;
    private String password;
    private String phoneNumber;
    private String email;
}
