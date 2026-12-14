package com.venom.http_request_demo.repository;

import com.venom.http_request_demo.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class UserRepositoryCopy {
    private final JdbcTemplate jdbcTemplate;

    public UserRepositoryCopy(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public User saveUser(User user){
        String sql = "INSERT INTO users (name, age) VALUES (?,?)";
        KeyHolder holder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps =  con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, user.getName());
            ps.setInt(2, user.getAge());
            return ps;
        }, holder);
        user.setId(holder.getKey().intValue());
        return user;
    }

    RowMapper<User> rowMapper = (rs, num) -> {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setAge(rs.getInt("age"));
        user.setName(rs.getString("name"));
        return user;
    };

    public List<User> findAllUsers(){
        String sql = "Select id, name, age FROM users";
        return jdbcTemplate.query(sql, rowMapper);
    }

    public User findUserById(int id){
        String sql = "Select name, age FROM users WHERE id = ?";
        List<User> result = jdbcTemplate.query(sql, rowMapper);
        return result.get(0);
    }

    public void updateUser(User user){
        String sql = "Update users set name = ?, age = ? where id = ?";
        jdbcTemplate.update(sql, user.getName(), user.getAge(), user.getId());
    }

    public void deleteUser(int id){
        String sql = "Delete from users where id = ?";
        jdbcTemplate.update(sql, id);
    }
}
