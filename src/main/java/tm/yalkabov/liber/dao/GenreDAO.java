package tm.yalkabov.liber.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import tm.yalkabov.liber.models.Genre;

import java.util.List;

@Component
public class GenreDAO {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public GenreDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public GenreDAO() {}

    public Genre get(int id) {
        return jdbcTemplate.query("SELECT * FROM genres WHERE id = ?", new Object[]{id}, new BeanPropertyRowMapper<>(Genre.class)).stream().findAny().orElse(null);
    }

    public List<Genre> index() {
        return jdbcTemplate.query("SELECT * FROM genres ORDER BY id", new BeanPropertyRowMapper<>(Genre.class));
    }

    public void save(Genre genre) {
        jdbcTemplate.update("INSERT INTO genres (tkmname, engname, runame) VALUES (?, ?, ?)", genre.getTkmName(), genre.getEngName(), genre.getRuName());
    }

    public void update(int id, Genre updatedGenre) {
        jdbcTemplate.update("UPDATE genres SET tkmname = ?, engname = ?, runame = ? WHERE id = ?", updatedGenre.getTkmName(), updatedGenre.getEngName(), updatedGenre.getRuName(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM genres WHERE id = ?", id);
    }

    public List<Genre> search(String searchF, String searchWord, String orderF, String order) {
        String sql="";
        if (searchF.equals("id")) {
            sql = "SELECT * FROM genres WHERE " + searchF + " = " + searchWord + " ORDER BY " + orderF + " " + order;
        }else {
            sql = "SELECT * FROM genres WHERE LOWER(" + searchF + ") LIKE LOWER('%" + searchWord + "%') ORDER BY " + orderF + " " + order;
        }
        if (searchWord.equals("")) {
            sql="SELECT * FROM genres ORDER BY " + orderF + " " + order;
        }
        return jdbcTemplate.query(sql, new Object[]{}, new BeanPropertyRowMapper<>(Genre.class));
    }
}
