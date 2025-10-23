package com.substring.database.dao;

import com.substring.database.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void  saveUser(User user)
    {
        String query = "insert into users values(?,?,?,?,?)";

        int rowsAffacted =jdbcTemplate.update(query,
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCity(),
                user.getPassword());

        System.out.println("user added :"+rowsAffacted);
    }

    public void delete(int userId)
    {
        String sql = " delete from users where id =?";
        jdbcTemplate.update(sql,userId);


    }

    public void updateUser(int id, User newUser)
    {
        String sql = " update users set name=?,email=? city=?,password=?";

        jdbcTemplate.update(sql,

                newUser.getName(),
                newUser.getEmail(),
                newUser.getCity(),
                newUser.getPassword(),
                id);
    }

    public User getUser(int userId)
    {
        String sql = "select * from users where user_id = ?";

        User user=jdbcTemplate.queryForObject(sql,new UserRowMapper(),
                userId);

        System.out.println(" user :"+ user);
        return user;

    }

    public void getAll()
    {
        String sql = " select * from users";
        List<User> users=jdbcTemplate.query(sql,
                new UserRowMapper());
    }


    public void search(String name)
    {
        String sql = "select * from users where name = ?";
        List<User> users=jdbcTemplate.query(sql,new UserRowMapper());
    }




}
