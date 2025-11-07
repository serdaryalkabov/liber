package tm.yalkabov.liber.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import tm.yalkabov.liber.models.Author;

import java.util.List;

@Component
public class AuthorDAO {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public AuthorDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public AuthorDAO() {}

    public Author get(int id) {
        if (id == 0) {
            return new Author();
        }
        return jdbcTemplate.query("SELECT * FROM authors WHERE id = ? ORDER BY id", new Object[]{id}, new BeanPropertyRowMapper<>(Author.class)).stream().findAny().orElse(null);
    }

    public List<Author> index() {
        return jdbcTemplate.query("SELECT * FROM authors ORDER BY id", new BeanPropertyRowMapper<>(Author.class));
    }

    public void save(Author author) {
        jdbcTemplate.update("INSERT INTO authors (tkmname, engname, runame) VALUES (?, ?, ?)", author.getTkmName(), author.getEngName(), author.getRuName());
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM authors WHERE id = ?", id);
    }

    public void update(int id, Author updatedAuthor) {
        jdbcTemplate.update("UPDATE authors SET tkmname = ?, engname = ?, runame = ? WHERE id = ?", updatedAuthor.getTkmName(), updatedAuthor.getEngName(), updatedAuthor.getRuName(), id);
    }

    public List<Author> search(String searchF, String searchWord, String orderF, String order) {
        String sql="";
        if (searchF.equals("id")) {
            sql = "SELECT * FROM authors WHERE " + searchF + " = " + searchWord + " ORDER BY " + orderF + " " + order;
        }else {
            sql = "SELECT * FROM authors WHERE LOWER(" + searchF + ") LIKE LOWER('%" + searchWord + "%') ORDER BY " + orderF + " " + order;
        }
        if (searchWord.equals("")) {
            sql="SELECT * FROM authors ORDER BY " + orderF + " " + order;
        }
        return jdbcTemplate.query(sql, new Object[]{}, new BeanPropertyRowMapper<>(Author.class));
    }
}
