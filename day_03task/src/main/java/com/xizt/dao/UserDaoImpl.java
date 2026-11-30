package com.xizt.dao;


import com.xizt.entity.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class UserDaoImpl implements UserDao{

    private DataSource dataSource;

    @Autowired
    public UserDaoImpl(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public int save(Team team) {
        String sql = "INSERT INTO team(tname, tid) VALUES (?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, team.getTname());
            statement.setInt(2, team.getTid());

            return statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("添加球队失败", e);
        }
    }

    @Override
    public void delete() {

    }


}
