package com.example.oblig_3_template.dao;


import com.example.oblig_3_template.model.AutoClicker;
import com.example.oblig_3_template.model.Upgrade;
import jakarta.persistence.EntityManager;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Repository
public class UpgradeDAOImpl implements UpgradeDAO{

    private  final JdbcTemplate jdbcTemplate;

    public UpgradeDAOImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

        private static final RowMapper<Upgrade> rowMapper = (rs, rowNum) ->
            new Upgrade(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("cost"),
                    rs.getString("title"),
                    rs.getInt("cpsmulti"),
                    rs.getInt("clickmulti")
            );



    @Override
    public List<Upgrade> getAll() {
        String sql = "SELECT * FROM  upgrade";
        return jdbcTemplate.query(sql,rowMapper);
    }

    @Override
    public Optional<Upgrade> getUpgrade(int theId) {
        String sql = "SELECT * FROM  upgrade WHERE id = ?";
        return jdbcTemplate.query(sql,rowMapper,theId).stream().findFirst();
    }

    @Override
    public int save(Upgrade upgrade) {
        String sql = "INSERT INTO upgrade(name,cost,title,cpsMulti,clickMulti) VALUES(?,?,?,?,?)";
        return jdbcTemplate.update(sql,upgrade.getName(),upgrade.getCost()
                ,upgrade.getTitle(),upgrade.getCpsMulti(),upgrade.getClickMulti());
    }

    @Override
    public int update(int theId,Upgrade u) {
        String sql = "UPDATE upgrade SET name = ?, cost = ?, title = ?, cpsMulti = ?, clickMulti = ? WHERE id = ?";
        return jdbcTemplate.update(
                sql,
                u.getName(),
                u.getCost(),
                u.getTitle(),
                u.getCpsMulti(),
                u.getClickMulti(),
                theId
        );
    }

    @Override
    public void remove(int TheId) {
        String sql = "DELETE FROM upgrade WHERE id = ?";
        jdbcTemplate.update(sql,TheId);

    }
}
