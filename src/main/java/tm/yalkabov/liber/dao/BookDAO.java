package tm.yalkabov.liber.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import tm.yalkabov.liber.models.Book;

import java.util.List;


@Component
public class BookDAO {
    private JdbcTemplate jdbcTemplate;

    @Autowired
    public BookDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public BookDAO() {}

    public void save(Book book) {
        jdbcTemplate.update("INSERT INTO books (title, publisher, downloads, pdfPath, epubpath, fb2path, year, genre1, genre2, genre3, tkmid, engid, ruid, author1, author2, author3, isbn, tkmannotation, engannotation, ruannotation, imgpath) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                book.getTitle(), book.getPublisher(), book.getDownloads(), book.getPdfpath(), book.getEpubpath(), book.getFb2path(), book.getYear(), book.getGenre1(), book.getGenre2(), book.getGenre3(), book.getTkmid(), book.getEngid(), book.getRuid(), book.getAuthor1(), book.getAuthor2(), book.getAuthor3(), book.getIsbn(), book.getTkmannotation(), book.getEngannotation(), book.getRuannotation(), book.getImgpath());
    }

    public Book get(int id) {
        return jdbcTemplate.query("SELECT * FROM books WHERE id=?", new Object[]{id}, new BeanPropertyRowMapper<>(Book.class)).stream().findAny().orElse(null);
    }

    public void update(int id, Book updatedBook) {
        jdbcTemplate.update("UPDATE books SET title = ?, publisher = ?, year = ?, genre1 = ?, genre2 = ?, genre3 = ?, tkmid = ?, engid = ?, ruid = ?, author1 = ?, author2 = ?, author3 = ?, isbn = ?, tkmannotation = ?, engannotation = ?, ruannotation = ? WHERE id = ?",
                updatedBook.getTitle(), updatedBook.getPublisher(), updatedBook.getYear(), updatedBook.getGenre1(), updatedBook.getGenre2(), updatedBook.getGenre3(), updatedBook.getTkmid(), updatedBook.getEngid(), updatedBook.getRuid(), updatedBook.getAuthor1(), updatedBook.getAuthor2(), updatedBook.getAuthor3(), updatedBook.getIsbn(), updatedBook.getTkmannotation(), updatedBook.getEngannotation(), updatedBook.getRuannotation(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM books WHERE id = ?", id);
    }

    public List<Book> index() {
        return jdbcTemplate.query("SELECT * FROM books ORDER BY id", new BeanPropertyRowMapper<>(Book.class));
    }

    public List<Book> search(String searchWord, String orderF, String order, String tkm, String eng, String ru) {
        String query;
        query="SELECT * FROM books WHERE LOWER(title) LIKE LOWER('%" + searchWord + "%') AND (";
        if (tkm.equals("on")) {
            query=query+"tkmid = -1 ";
        }
        if (eng.equals("on")) {
            if (tkm.equals("on")) {
                query=query+"OR ";
            }
            query=query+"engid = -1 ";
        }
        if (ru.equals("on")) {
            if (tkm.equals("on") || eng.equals("on")) {
                query=query+"OR ";
            }
            query=query+"ruid = -1 ";
        }
        query=query+") ORDER BY " + orderF + " " + order;
        System.out.println(query);
        return jdbcTemplate.query(query, new Object[]{}, new BeanPropertyRowMapper<>(Book.class));
    }

    public List<Book> searchWithPublisher(String searchWord, String orderF, String order, String tkm, String eng, String ru, int publisher) {
        String query;
        query="SELECT * FROM books WHERE LOWER(title) LIKE LOWER('%" + searchWord + "%') AND (";
        if (tkm.equals("on")) {
            query=query+"tkmid = -1 ";
        }
        if (eng.equals("on")) {
            if (tkm.equals("on")) {
                query=query+"OR ";
            }
            query=query+"engid = -1 ";
        }
        if (ru.equals("on")) {
            if (tkm.equals("on") || eng.equals("on")) {
                query=query+"OR ";
            }
            query=query+"ruid = -1 ";
        }
        query=query+") AND publisher = '" + publisher + "' ORDER BY " + orderF + " " + order;
        System.out.println(query);
        return jdbcTemplate.query(query, new Object[]{}, new BeanPropertyRowMapper<>(Book.class));
    }

    public List<Book> searchWithGenre(String searchWord, String orderF, String order, String tkm, String eng, String ru, int genre) {
        String query;
        query="SELECT * FROM books WHERE LOWER(title) LIKE LOWER('%" + searchWord + "%') AND (";
        if (tkm.equals("on")) {
            query=query+"tkmid = -1 ";
        }
        if (eng.equals("on")) {
            if (tkm.equals("on")) {
                query=query+"OR ";
            }
            query=query+"engid = -1 ";
        }
        if (ru.equals("on")) {
            if (tkm.equals("on") || eng.equals("on")) {
                query=query+"OR ";
            }
            query=query+"ruid = -1 ";
        }
        query=query+") AND (genre1 = '" + genre + "' OR genre2 = '" + genre + "' OR genre3 = '" + genre + "') ORDER BY " + orderF + " " + order;
        System.out.println(query);
        return jdbcTemplate.query(query, new Object[]{}, new BeanPropertyRowMapper<>(Book.class));
    }

    public List<Book> searchWithAuthor(String searchWord, String orderF, String order, String tkm, String eng, String ru, int author) {
        String query;
        query="SELECT * FROM books WHERE LOWER(title) LIKE LOWER('%" + searchWord + "%') AND (";
        if (tkm.equals("on")) {
            query=query+"tkmid = -1 ";
        }
        if (eng.equals("on")) {
            if (tkm.equals("on")) {
                query=query+"OR ";
            }
            query=query+"engid = -1 ";
        }
        if (ru.equals("on")) {
            if (tkm.equals("on") || eng.equals("on")) {
                query=query+"OR ";
            }
            query=query+"ruid = -1 ";
        }
        query=query+") AND (author1 = '" + author + "' OR author2 = '" + author + "' OR author3 = '" + author + "') ORDER BY " + orderF + " " + order;
        System.out.println(query);
        return jdbcTemplate.query(query, new Object[]{}, new BeanPropertyRowMapper<>(Book.class));
    }

    public void increaseDownload(int id) {
        Book book = jdbcTemplate.query("SELECT * FROM books WHERE id = ?", new Object[]{id}, new BeanPropertyRowMapper<>(Book.class)).stream().findAny().orElse(null);
        jdbcTemplate.update("UPDATE books SET downloads = ?", book.getDownloads()+1);
    }
}
