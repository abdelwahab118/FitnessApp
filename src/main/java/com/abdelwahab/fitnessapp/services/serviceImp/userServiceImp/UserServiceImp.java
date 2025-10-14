package com.abdelwahab.fitnessapp.services.serviceImp.userServiceImp;

import com.abdelwahab.fitnessapp.dao.SpringDataOperations;
import com.abdelwahab.fitnessapp.exceptions.DataOperationException;
import com.abdelwahab.fitnessapp.models.userModels.User;
import com.abdelwahab.fitnessapp.services.servicesInterface.userServiceInterfaces.UserServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
public class UserServiceImp implements UserServiceInterface {
    private final SpringDataOperations springDataOperations;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImp(SpringDataOperations springDataOperations, PasswordEncoder passwordEncoder) {
        this.springDataOperations = springDataOperations;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(rollbackFor = DataOperationException.class)
    public void registerUser(User user, String encodedPassword) {
        try {
            String sqlInsertUser = "INSERT INTO users(user_name, password, email) VALUES (:user_name, :password, :email)";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", user.getUserName())
                    .addValue("email", user.getEmail())
                    .addValue("password", encodedPassword);
            int affectedRows = springDataOperations.executeCommand(sqlInsertUser, parameterSource);
            if (affectedRows < 1) {
                throw new RuntimeException("Failed to register user");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to register user", e);
        }
    }

    @Override
    public Optional<User> getUserByEmailOrUsername(String emailOrUsername) {
        try {
            String sqlGetUserByEmailOrUsername = "SELECT * FROM users WHERE user_name = :user_name OR email = :email";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", emailOrUsername)
                    .addValue("email", emailOrUsername);
            return springDataOperations.querySingle(sqlGetUserByEmailOrUsername, parameterSource, User.class);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean isUsernameExist(String Username) {
        try {
            String sql = "SELECT COUNT(*) FROM users WHERE user_name = :user_name";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", Username);
            Optional<Integer> result = springDataOperations.querySingle(sql, parameterSource, Integer.class);
            return result.orElse(0) > 0;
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
            Optional<Integer> result = springDataOperations.querySingle(sql, parameterSource, Integer.class);
            return result.orElse(0) > 0;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<User> findById(UUID id) {
        try {
            String sql = "SELECT * FROM users WHERE user_id = :user_id";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_id", id);
            return springDataOperations.querySingle(sql, parameterSource, User.class);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean isValidCredentials(String userName, String inputPassword) {
        try {
            String sql = "SELECT password FROM users WHERE user_name = :user_name OR email = :email";
            MapSqlParameterSource parameterSource = new MapSqlParameterSource()
                    .addValue("user_name", userName)
                    .addValue("email", userName);
            Optional<String> password = springDataOperations.querySingle(sql, parameterSource, String.class);
            if (password.isEmpty()) {
                return false;
            }
            return passwordEncoder.matches(inputPassword, password.get());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
