package io.github.mortenjenne.services;

import io.github.mortenjenne.entities.User;
import io.github.mortenjenne.exception.DatabaseException;
import io.github.mortenjenne.persistence.UserMapper;
import java.security.MessageDigest;
import java.util.Base64;

public class Userimpl implements UserService{

    private final UserMapper userMapper;

    public Userimpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
    @Override
    public User getUserById(int userId) throws DatabaseException {
        validateUserId(userId);
        return userMapper.getUserById(userId);
    }

    @Override
    public boolean deleteUser(int userId) throws DatabaseException {
        validateUserId(userId);
        return userMapper.deleteMember(userId);
    }

    @Override
    public User registerUser(String firstName, String lastName, String password, String phoneNumber, String email) throws DatabaseException {
        validateFirstName(firstName);
        validateLastName(lastName);
        validateEmail(email);
        validatePassword(password);
        validatePhoneNumber(phoneNumber);

        String hashedPassword = hashPassword(password);

        return userMapper.createUser(firstName,lastName,hashedPassword,phoneNumber,email);
    }

    @Override
    public User authenticateUser(String email, String password) {
        return null;
    }

    @Override
    public boolean updateUser(User user) throws DatabaseException {
        return false;
    }

    private void validateLastName(String lastname) {
    }

    private void validateFirstName(String firstname) {
    }

    private void validateUserId(int userId) throws DatabaseException {
        if (userId <= 0) {
            throw new IllegalArgumentException("User ID must be positive");
        }
    }

    private void validateEmail(String email) throws DatabaseException {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        // Email format check
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Invalid email format");
        }

        // Check om email allerede eksisterer
        if (userMapper.emailExists(email)){
            throw new IllegalArgumentException("Email already exists");
        }
    }


        private void validatePassword(String password) {
            if (password == null || password.length() < 8) {
                throw new IllegalArgumentException("Password must be at least 8 characters");
            }

            // Krav til password styrke
            if (!password.matches(".*[A-Z].*")) {
                throw new IllegalArgumentException("Password must contain uppercase letter");
            }

            if (!password.matches(".*[0-9].*")) {
                throw new IllegalArgumentException("Password must contain a number");
            }
        }

       private void validatePhoneNumber(String phoneNumber) {
      }


    private String hashPassword(String plainPassword) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedBytes = md.digest(plainPassword.getBytes());
            return Base64.getEncoder().encodeToString(hashedBytes);
        } catch (Exception e) {
            throw new RuntimeException("Password hashing failed", e);
        }
    }

}
