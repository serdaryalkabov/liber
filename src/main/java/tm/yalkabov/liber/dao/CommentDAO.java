package tm.yalkabov.liber.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import tm.yalkabov.liber.models.Comment;
import tm.yalkabov.liber.models.Genre;

import java.sql.Date;
import java.util.List;

@Component
public class CommentDAO {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public CommentDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Comment get(int id) {
        return jdbcTemplate.query("SELECT * FROM comms WHERE id = ?", new Object[]{id}, new BeanPropertyRowMapper<>(Comment.class)).stream().findAny().orElse(null);
    }

    public List<Comment> index() {
        return jdbcTemplate.query("SELECT * FROM comms WHERE checked = 'n' ORDER BY id DESC", new BeanPropertyRowMapper<>(Comment.class));
    }

    public List<Comment> indexCheckedLang(String lang) {
        return jdbcTemplate.query("SELECT * FROM comms WHERE checked = 'y' ORDER BY id DESC", new BeanPropertyRowMapper<>(Comment.class));
    }

    public List<Comment> indexChecked() {
        return jdbcTemplate.query("SELECT * FROM comms WHERE checked = 'y' ORDER BY id", new BeanPropertyRowMapper<>(Comment.class));
    }

    public void save(Comment comm) {
        jdbcTemplate.update("INSERT INTO comms (bookid, fname, sname, email, pw, comm, checked, dt, lang) VALUES (?, ?, ?, ?, ?, ?, 'n', ?, ?)", comm.getBookid(), comm.getFname(), comm.getSname(), comm.getEmail(), comm.getPw(), comm.getComm(), new Date(System.currentTimeMillis()), comm.getLang());
    }

    public List<Comment> getFromBookId(int bookid, String lang) {
        return jdbcTemplate.query("SELECT * FROM comms WHERE bookid = ? AND checked = 'y' AND lang = ? ", new Object[]{bookid, lang}, new BeanPropertyRowMapper<>(Comment.class));
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM comms WHERE id = ?", id);
    }

    public void check(int id) {
        jdbcTemplate.update("UPDATE comms SET checked = 'y' WHERE id = ?", id);
    }

    public List<Comment> search(String searchF, String searchWord, String orderF, String order, String checked) {
        String sql="";
        if (searchF.equals("id")) {
            sql = "SELECT * FROM comms WHERE " + searchF + " = " + searchWord + " AND checked = '" + checked + "' ORDER BY " + orderF + " " + order;
        }else {
            sql = "SELECT * FROM comms WHERE LOWER(" + searchF + ") LIKE LOWER('%" + searchWord + "%') AND checked = '" + checked + "' ORDER BY " + orderF + " " + order;
        }
        if (searchWord.equals("")) {
            sql="SELECT * FROM comms WHERE checked = '" + checked + "' ORDER BY " + orderF + " " + order;
        }
        return jdbcTemplate.query(sql, new Object[]{}, new BeanPropertyRowMapper<>(Comment.class));
    }

}
