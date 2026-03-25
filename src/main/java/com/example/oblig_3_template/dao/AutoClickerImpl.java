package com.example.oblig_3_template.dao;

import com.example.oblig_3_template.model.AutoClicker;
import jakarta.persistence.EntityManager;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AutoClickerImpl implements AutoClickerDAO {

    private  final JdbcTemplate jdbcTemplate;

    public AutoClickerImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static final RowMapper<AutoClicker> rowMapper = (rs, rowNum) ->
            new AutoClicker(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("cost"),
                    rs.getInt("cps"),
                    rs.getString("title")
            );

    @Override
    public List<AutoClicker> getAll() {
        String sql = "SELECT * FROM autoclicker";
        return jdbcTemplate.query(sql,rowMapper);
    }

    @Override
    public Optional<AutoClicker> getAutoClicker(int theId) {
        String sql = "SELECT * FROM autoclicker WHERE id = ?";
        return jdbcTemplate.query(sql,rowMapper,theId)
                .stream()
                .findFirst();
    }

    @Override
    public int save(AutoClicker autoClicker) {
        String sql = "INSERT INTO autoclicker(id,name,cost,cps,title) VALUES(?,?,?,?,?)";
        return jdbcTemplate.update(sql,autoClicker.getId(),autoClicker.getName(),autoClicker.getCost(),
                autoClicker.getCps(),autoClicker.getTitle());
    }

    @Override
    public int update(int id,AutoClicker a) {
        String sql = "UPDATE autoclicker SET name = ?, cost = ?, cps = ?, title = ? WHERE id = ?";
        return jdbcTemplate.update(
                sql,
                a.getName(),
                a.getCost(),
                a.getCps(),
                a.getTitle(),
                id
        );
    }

    @Override
    public void remove(int TheId) {
        String sql = "DELETE FROM autoclicker WHERE id = ?";
        jdbcTemplate.update(sql,TheId);
    }
}
