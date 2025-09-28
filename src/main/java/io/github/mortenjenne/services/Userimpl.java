package io.github.mortenjenne.services;

import io.github.mortenjenne.entities.User;
import io.github.mortenjenne.exception.DatabaseException;
import io.github.mortenjenne.persistence.UserMapper;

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
    public User insertUser(User user) throws DatabaseException {
        return null;
    }

    @Override
    public boolean updateUser(User user) throws DatabaseException {
        return false;
    }

    private void validateUserId(int userId) throws DatabaseException {
        if (userId <= 0) {
            throw new IllegalArgumentException("User ID must be positive");
        }
    }
}
