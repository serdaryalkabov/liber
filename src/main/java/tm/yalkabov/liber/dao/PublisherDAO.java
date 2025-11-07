package tm.yalkabov.liber.dao;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import tm.yalkabov.liber.models.Publisher;

import java.util.List;

@Component
public class PublisherDAO {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public PublisherDAO(JdbcTemplate jdbcTemplate) {this.jdbcTemplate = jdbcTemplate;}

    public PublisherDAO() {}

    public Publisher get(int id) {
        return jdbcTemplate.query("SELECT * FROM publishers WHERE id = ?", new Object[]{id}, new BeanPropertyRowMapper<>(Publisher.class)).stream().findAny().orElse(null);
    }

    public List<Publisher> index() {
        return jdbcTemplate.query("SELECT * FROM publishers ORDER BY id", new BeanPropertyRowMapper<>(Publisher.class));
    }

    public void save(Publisher publisher) {
        jdbcTemplate.update("INSERT INTO publishers (name) VALUES (?)", publisher.getName());
    }

    public void update(int id, Publisher updatedPublisher) {
        jdbcTemplate.update("UPDATE publishers SET name = ? WHERE id = ?", updatedPublisher.getName(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM publishers WHERE id = ?", id);
    }

    public List<Publisher> search(String searchF, String searchWord, String orderF, String order) {
        String sql="";
        if (searchF.equals("id")) {
            sql = "SELECT * FROM publishers WHERE " + searchF + " = " + searchWord + " ORDER BY " + orderF + " " + order;
        }else {
            sql = "SELECT * FROM publishers WHERE LOWER(" + searchF + ") LIKE LOWER('%" + searchWord + "%') ORDER BY " + orderF + " " + order;
        }
        if (searchWord.equals("")) {
            sql="SELECT * FROM publishers ORDER BY " + orderF + " " + order;
        }
        return jdbcTemplate.query(sql, new Object[]{}, new BeanPropertyRowMapper<>(Publisher.class));
    }
}
