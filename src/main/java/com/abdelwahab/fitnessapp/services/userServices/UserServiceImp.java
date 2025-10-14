package com.abdelwahab.fitnessapp.services.userServices;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.models.userModels.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImp implements UserServiceInterface {
    private final SpringDataOperations springDataOperations;

    @Autowired
    public UserServiceImp(SpringDataOperations springDataOperations) {
        this.springDataOperations = springDataOperations;
    }

    @Override
    public void registerUser(User user, String encodedPassword) {
        try {
            String sqlInsertUser = "INSERT INTO users(user_name, password, email, user_role) VALUES (:user_name, :password, :email, :user_role)";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", user.getUserName())
                    .addValue("email", user.getEmail())
                    .addValue("password", encodedPassword)
                    .addValue("user_role", user.getUserRole() == null ? "USER" : user.getUserRole());
            int affectedRows = springDataOperations.executeCommand(sqlInsertUser, parameterSource);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<User> getUserByEmailOrUsername(String emailOrUsername) {
        try {
            String sqlGetUserByEmailOrUsername = "SELECT * FROM users WHERE user_name = :user_name OR email = :email";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", emailOrUsername)
                    .addValue("email", emailOrUsername);
            List<User> userList = springDataOperations.queryData(sqlGetUserByEmailOrUsername, parameterSource, User.class);
            return userList.stream().findFirst();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean isUsernameExist(String Username) {
        try {
            String sql = "SELECT COUNT(*) FROM users WHERE username = :username";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("username", Username);
            List<Integer> result = springDataOperations.queryData(sql, parameterSource, Integer.class);
            return result.get(0) > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isEmailExist(String email) {
        try {
            String sql = "SELECT COUNT(*) FROM users WHERE email = :email";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("email", email);
            List<Integer> result = springDataOperations.queryData(sql, parameterSource, Integer.class);
            return result.get(0) > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<User> findById(UUID id) {
        try {
            String sql = "SELECT * FROM users WHERE id = :id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("id", id);
            List<User> userList = springDataOperations.queryData(sql, parameterSource, User.class);
            return userList.stream().findFirst();
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<String> getPasswordByUserName(String userName) {
        try {
            String sql = "SELECT password FROM users WHERE user_name = :user_name";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", userName);
            List<String> result = springDataOperations.queryData(sql, parameterSource, String.class);
            return result.stream().findFirst();
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
