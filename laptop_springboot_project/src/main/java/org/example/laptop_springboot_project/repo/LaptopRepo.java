
package org.example.laptop_springboot_project.repo;

import org.example.laptop_springboot_project.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class LaptopRepo {

    @Autowired
    private JdbcTemplate jdbc;

    // Save laptop
    public void save(Laptop lap) {
        String query = "insert into laptop(id,name,price,ram) values(?,?,?,?)";

        int rows = jdbc.update(query,
                lap.getId(),
                lap.getName(),
                lap.getPrice(),
                lap.getRam());

        System.out.println(rows);
    }

    // RowMapper
    RowMapper<Laptop> rowMapper = new RowMapper<Laptop>() {
        @Override
        public Laptop mapRow(ResultSet rs, int rowNum) throws SQLException {

            Laptop lap = new Laptop();

            lap.setId(rs.getInt("id"));
            lap.setName(rs.getString("name"));
            lap.setPrice(rs.getInt("price"));
            lap.setRam(rs.getInt("ram"));

            return lap;
        }
    };

    // Get all laptops
    public List<Laptop> findAll() {
        String query = "select * from laptop";
        return jdbc.query(query, rowMapper);
    }

    // Get laptop by ID
    public Laptop getById(int id) {
        String query = "select * from laptop where id=?";

        return jdbc.queryForObject(query, rowMapper, id);
    }
}
