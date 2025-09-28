package io.github.mortenjenne.services;

import io.github.mortenjenne.entities.User;
import io.github.mortenjenne.exception.DatabaseException;

public interface UserService {
    public User getUserById(int userId) throws DatabaseException;
    public boolean deleteUser(int userId) throws DatabaseException;
    public User registerUser(String firstName, String lastName, String password, String phoneNumber, String email) throws DatabaseException;
    public User authenticateUser(String email, String password);
    public boolean updateUser(User user) throws DatabaseException;
}
