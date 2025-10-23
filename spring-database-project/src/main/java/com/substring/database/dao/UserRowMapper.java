package com.substring.database.dao;

import com.substring.database.entity.User;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRowMapper  implements RowMapper<User> {
    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {

        User user = new User();
        user.setId(rs.getInt("user_id"));
        user.setName((rs.getString("name")));
        user.setEmail(rs.getString("email"));
        user.setCity(rs.getString("city"));
        user.setPassword(rs.getString("password"));
        return user;
    }
}
