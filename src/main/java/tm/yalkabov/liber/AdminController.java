package tm.yalkabov.liber;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tm.yalkabov.liber.dao.*;
import tm.yalkabov.liber.models.*;

import javax.servlet.http.HttpSession;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;

@Controller
@RequestMapping(value = "/admin", produces = "application/json;charset=UTF-8")
public class AdminController {
    private final AuthorDAO authorDAO;
    private final BookDAO bookDAO;
    private final GenreDAO genreDAO;
    private final PublisherDAO publisherDAO;
    private final CommentDAO commentDAO;

    @Autowired
    public AdminController(AuthorDAO authorDAO, BookDAO bookDAO, GenreDAO genreDAO, PublisherDAO publisherDAO, CommentDAO commentDAO) {
        this.authorDAO = authorDAO;
        this.bookDAO = bookDAO;
        this.genreDAO = genreDAO;
        this.publisherDAO = publisherDAO;
        this.commentDAO = commentDAO;
    }

    @GetMapping("/{lang}/addBook")
    public String addBookPage(@PathVariable("lang") String lang, Model model) {
        String page="admin/addBookTM";
        Book book = new Book();
        model.addAttribute("genres", genreDAO.index());
        model.addAttribute("book", book);
        model.addAttribute("authors", authorDAO.index());
        model.addAttribute("publishers", publisherDAO.index());
        switch(lang) {
            case "tkm":
                page="admin/addBookTM";
                break;
            case "ru":
                page="admin/addBookRU";
                break;
            case "eng":
                page="admin/addBookENG";
                break;
        }
        return page;
    }

    @PostMapping("/books/search")
    public String searchBooks(Model model, @RequestParam("searchF") String searchF, @RequestParam("searchWord") String searchWord, @RequestParam("orderF") String orderF, @RequestParam("order") String order, @RequestParam(value = "tkm", required = false) String tkm, @RequestParam(value = "eng", required = false) String eng, @RequestParam(value = "ru", required = false) String ru) {
        if (tkm == null) {
            tkm="off";
        }
        if (eng == null) {
            eng="off";
        }
        if (ru == null) {
            ru="off";
        }
        model.addAttribute("books", bookDAO.search(searchWord, orderF, order, tkm, eng, ru));
        model.addAttribute("countNumber", bookDAO.search(searchWord, orderF, order, tkm, eng, ru).size());

        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("genreDAO", genreDAO);
        model.addAttribute("publisherDAO", publisherDAO);

        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);
        model.addAttribute("tkm", tkm);
        model.addAttribute("eng", eng);
        model.addAttribute("ru", ru);
//        System.out.println(eng);
        return "admin/searchBook";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBookPage(@PathVariable("id") int id, Model model) {
        model.addAttribute("book", bookDAO.get(id));
        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("genreDAO", genreDAO);
        model.addAttribute("publisherDAO", publisherDAO);
        return "admin/deleteBook";
    }

    @PostMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable("id") int id) {
        bookDAO.delete(id);
        return "redirect:/admin/books";
    }

    @PostMapping("/{lang}/addBook")
    public String saveBookPage(@PathVariable("lang") String lang,
                               @RequestParam("title") String title, @RequestParam("isbn") String isbn,
                               @RequestParam("year") int year, @RequestParam("author1") int author1,
                               @RequestParam(value = "author2", required = false) Integer author2, @RequestParam(value = "author3", required = false) Integer author3,
                               @RequestParam("publisher") int publisher, @RequestParam("genre1") int genre1,
                               @RequestParam(value = "genre2", required = false) Integer genre2, @RequestParam(value = "genre3", required = false) Integer genre3,
                               @RequestParam(value = "tkmid", required = false) Integer tkmid, @RequestParam(value = "engid", required = false) Integer engid,
                               @RequestParam(value = "ruid", required = false) Integer ruid, @RequestParam("tkmannotation") String tkmannotation,
                               @RequestParam("engannotation") String engannotation, @RequestParam("ruannotation") String ruannotation,
                               @RequestParam(value = "pdfpath", required = false) MultipartFile pdfpath, @RequestParam(value = "epubpath", required = false) MultipartFile epubpath,
                               @RequestParam(value = "fb2path", required = false) MultipartFile fb2path, @RequestParam("imgpath") MultipartFile imgpath,
                               HttpSession httpSession) {
        Book book = new Book();
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setYear(year);
        book.setAuthor1(author1);
        if (author2 != null && !author2.equals(author1) && !author2.equals(author3)) {
            book.setAuthor2(author2);
        }
        if (author3 != null && !author3.equals(author1) && !author3.equals(author2)) {
            book.setAuthor3(author3);
        }
        book.setPublisher(publisher);
        book.setGenre1(genre1);
        if (genre2 != null && !genre2.equals(genre1) && !genre2.equals(genre3)) {
            book.setGenre2(genre2);
        }
        if (genre3 != null && !genre3.equals(genre1) && !genre3.equals(genre2)) {
            book.setGenre3(genre3);
        }
        if (tkmid != null && tkmid != engid && tkmid != ruid) {
            book.setTkmid(tkmid);
        }
        if (engid != null && engid != tkmid && engid != ruid) {
            book.setEngid(engid);
        }
        if (ruid != null && ruid != tkmid && ruid != engid) {
            book.setRuid(ruid);
        }

        book.setTkmannotation(tkmannotation);
        book.setEngannotation(engannotation);
        book.setRuannotation(ruannotation);

        book.setImgpath(lang+"/"+imgpath.getOriginalFilename());

        if (!pdfpath.getOriginalFilename().isEmpty()) {
            book.setPdfpath(lang+"\\pdf\\"+pdfpath.getOriginalFilename());
        }
        if (!epubpath.getOriginalFilename().isEmpty()) {
            book.setEpubpath(lang+"\\epub\\"+epubpath.getOriginalFilename());
        }
        if (!fb2path.getOriginalFilename().isEmpty()) {
            book.setFb2path(lang+"\\fb2\\"+fb2path.getOriginalFilename());
        }

        System.out.println(httpSession.getServletContext().getRealPath("/"));
        String epubfilename = epubpath.getOriginalFilename();
        String pdffilename = pdfpath.getOriginalFilename();
        String fb2filename = fb2path.getOriginalFilename();
        String imgfilename = imgpath.getOriginalFilename();
        String path = httpSession.getServletContext().getRealPath("/");

            try {
                byte epubbarr[]=epubpath.getBytes();
                byte pdfbarr[]=pdfpath.getBytes();
                byte fb2barr[]=fb2path.getBytes();
                byte imgbarr[]=imgpath.getBytes();

                BufferedOutputStream epubbout = new BufferedOutputStream(new FileOutputStream(path + "/resources/books/" + lang + "/epub/" + epubfilename));
                BufferedOutputStream pdfbout = new BufferedOutputStream(new FileOutputStream(path + "/resources/books/" + lang + "/pdf/" + pdffilename));
                BufferedOutputStream fb2bout = new BufferedOutputStream(new FileOutputStream(path + "/resources/books/" + lang + "/fb2/" + fb2filename));
                BufferedOutputStream imgbout = new BufferedOutputStream(new FileOutputStream(path + "/resources/static/img/" + lang + "/" + imgfilename));

                if (!epubpath.getOriginalFilename().isEmpty()) {
                    epubbout.write(epubbarr);
                }
                if (!pdfpath.getOriginalFilename().isEmpty()) {
                    pdfbout.write(pdfbarr);
                }
                if (!fb2path.getOriginalFilename().isEmpty()) {
                    fb2bout.write(fb2barr);
                }
                if (!imgpath.getOriginalFilename().isEmpty()) {
                    imgbout.write(imgbarr);
                }

                epubbout.flush();
                pdfbout.flush();
                fb2bout.flush();
                imgbout.flush();

                epubbout.close();
                pdfbout.close();
                fb2bout.close();
                imgbout.close();
            }catch(Exception e) {
                System.out.println(e);
            }
        bookDAO.save(book);
        return "redirect:/admin/books";
    }

//    @GetMapping("/{lang}/editBook/{id}")
//    public String showEditForm(@PathVariable("lang") String lang, @PathVariable("id") int id, Model model) {
//        model.addAttribute("book", bookDAO.get(id));
//        return "admin/editBookTM";
//    }

    @GetMapping("/authors")
    public String authors(Model model) {
        model.addAttribute("authors", authorDAO.index());
        return "admin/authors";
    }

    @PostMapping("/addAuthor")
    public String saveAuthorPage(@RequestParam("tkmName") String tkmname, @RequestParam("engName") String engname, @RequestParam("ruName") String runame) {
        Author author = new Author(tkmname, engname, runame);
        authorDAO.save(author);
        return "redirect:/admin/authors";
    }

    @GetMapping("/addAuthor")
    public String addAuthorPage(Model model) {
        Author author = new Author();
        model.addAttribute("author", author);
        return "admin/addAuthor";
    }

    @GetMapping("/authors/edit/{id}")
    public String editAuthorPage(Model model, @PathVariable("id") int id) {
        model.addAttribute("author", authorDAO.get(id));
        return "admin/editAuthor";
    }

    @PostMapping("/authors/edit/{id}")
    public String editAuthorSave(@RequestParam("tkmName") String tkmName,@RequestParam("engName") String engName,@RequestParam("ruName") String ruName, @PathVariable("id") int id) {
        Author updatedAuthor = new Author(tkmName, engName, ruName);
        authorDAO.update(id, updatedAuthor);
        System.out.println(updatedAuthor.getTkmName());
        return "redirect:/admin/authors";
    }

    @GetMapping("/authors/delete/{id}")
    public String deleteAuthorPage(@PathVariable("id") int id, Model model) {
        model.addAttribute("author", authorDAO.get(id));
        return "admin/deleteAuthor";
    }

    @PostMapping("/authors/delete/{id}")
    public String deleteAuthorSave(@PathVariable("id") int id) {
        authorDAO.delete(id);
        return "redirect:/admin/authors";
    }

    @GetMapping("/authors/search")
    public String searchAuthorPage() {
        return "admin/searchAuthor";
    }

    @PostMapping(value = "/authors/search", produces = "application/json;charset=UTF-8")
    public String searchAuthor(Model model, @RequestParam(value = "searchWord", required = false) String searchWord, @RequestParam(value = "searchF", required = false) String searchF, @RequestParam(value = "orderF", required = false) String orderF, @RequestParam(value = "order", required = false) String order) {
        model.addAttribute("authors", authorDAO.search(searchF, searchWord, orderF, order));
        model.addAttribute("countNumber", authorDAO.search(searchF, searchWord, orderF, order).size());
        model.addAttribute("searchF", searchF);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);
        return "admin/searchAuthor";
    }

    @GetMapping("/genres")
    public String showGenres(Model model) {
        model.addAttribute("genres", genreDAO.index());
        return "admin/genres";
    }

    @GetMapping("/addGenre")
    public String addGenrePage(Model model) {
        model.addAttribute("genre", new Genre());
        return "admin/addGenre";
    }

    @PostMapping("/addGenre")
    public String addGenreSave(@RequestParam("tkmName") String tkmName, @RequestParam("engName") String engName, @RequestParam("ruName") String ruName) {
        genreDAO.save(new Genre(tkmName, engName, ruName));
        return "redirect:/admin/genres";
    }

    @GetMapping("/genres/edit/{id}")
    public String editGenrePage(@PathVariable("id") int id, Model model) {
        model.addAttribute("genre", genreDAO.get(id));
        return "admin/editGenre";
    }

    @PostMapping("/genres/edit/{id}")
    public String editGenreSave(@PathVariable("id") int id, @RequestParam("tkmName") String tkmName, @RequestParam("engName") String engName, @RequestParam("ruName") String ruName) {
        genreDAO.update(id, new Genre(tkmName, engName, ruName));
        return "redirect:/admin/genres";
    }

    @GetMapping("/genres/delete/{id}")
    public String deleteGenrePage(@PathVariable("id") int id, Model model) {
        model.addAttribute("genre", genreDAO.get(id));
        return "admin/deleteGenre";
    }

    @PostMapping("/genres/delete/{id}")
    public String deleteGenreSave(@PathVariable("id") int id) {
        genreDAO.delete(id);
        return "redirect:/admin/genres";
    }

    @PostMapping("/genres/search")
    public String searchGenrePage(Model model, @RequestParam("searchF") String searchF, @RequestParam("searchWord") String searchWord, @RequestParam("orderF") String orderF, @RequestParam("order") String order) {
        model.addAttribute("genres", genreDAO.search(searchF, searchWord, orderF, order));
        model.addAttribute("countNumber", genreDAO.search(searchF, searchWord, orderF, order).size());
        model.addAttribute("searchF", searchF);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);
        return "admin/searchGenre";
    }

    @GetMapping("/publishers")
    public String showPublishers(Model model) {
        model.addAttribute("publishers", publisherDAO.index());
        return "admin/publishers";
    }

    @GetMapping("/addPublisher")
    public String addPublisherPage(Model model) {
        model.addAttribute("publisher", new Publisher());
        return "admin/addPublisher";
    }

    @PostMapping("/addPublisher")
    public String addPublisherSave(@RequestParam("name") String name) {
        publisherDAO.save(new Publisher(name));
        return "redirect:/admin/publishers";
    }

    @GetMapping("/publishers/edit/{id}")
    public String editPublisherPage(@PathVariable("id") int id, Model model) {
        model.addAttribute("publisher", publisherDAO.get(id));
        return "admin/editPublisher";
    }

    @PostMapping("/publishers/edit/{id}")
    public String editPublisherSave(@PathVariable("id") int id, @RequestParam("name") String name) {
        publisherDAO.update(id, new Publisher(name));
        return "redirect:/admin/publishers";
    }

    @GetMapping("/publishers/delete/{id}")
    public String deletePublisherPage(@PathVariable("id") int id, Model model) {
        model.addAttribute("publisher", publisherDAO.get(id));
        return "admin/deletePublisher";
    }

    @PostMapping("/publishers/delete/{id}")
    public String deletePublisherSave(@PathVariable("id") int id) {
        publisherDAO.delete(id);
        return "redirect:/admin/publishers";
    }

    @PostMapping("/publishers/search")
    public String searchPublishers(Model model, @RequestParam("searchF") String searchF, @RequestParam("searchWord") String searchWord, @RequestParam("orderF") String orderF, @RequestParam("order") String order) {
        model.addAttribute("publishers", publisherDAO.search(searchF, searchWord, orderF, order));
        model.addAttribute("countNumber", publisherDAO.search(searchF, searchWord, orderF, order).size());
        model.addAttribute("searchF", searchF);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);
        return "admin/searchPublisher";
    }

    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", bookDAO.index());
        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("genreDAO", genreDAO);
        model.addAttribute("publisherDAO", publisherDAO);
        return "admin/books";
    }

    @GetMapping("/comments")
    public String showComments(Model model) {
        model.addAttribute("comments", commentDAO.index());
        return "admin/comments";
    }

    @GetMapping("/checkedComments")
    public String showCheckedComments(Model model) {
        model.addAttribute("comments", commentDAO.indexChecked());
        return "admin/checkedComments";
    }

    @GetMapping("/comments/delete/{id}")
    public String deleteCommentPage(@PathVariable("id") int id, Model model) {
        model.addAttribute("comment", commentDAO.get(id));
        return "admin/deleteComment";
    }

    @PostMapping("/comments/delete/{id}")
    public String deleteComment(@PathVariable("id") int id) {
        commentDAO.delete(id);
        return "redirect:/admin/comments";
    }

    @GetMapping("/comments/{id}")
    public String showComment(@PathVariable("id") int id, Model model) {
        model.addAttribute("comment", commentDAO.get(id));
        model.addAttribute("bookDAO", bookDAO);
        model.addAttribute("authorDAO", authorDAO);
        return "admin/comment";
    }

    @GetMapping("/comments/check/{id}")
    public String checkComment(@PathVariable("id") int id, Model model) {
        model.addAttribute("comment", commentDAO.get(id));
        model.addAttribute("bookDAO", bookDAO);
        model.addAttribute("authorDAO", authorDAO);
        return "admin/checkComment";
    }

    @GetMapping("/comments/confirmCheck/{id}")
    public String confirmCheck(@PathVariable("id") int id) {
        commentDAO.check(id);
        return "redirect:/admin/comments";
    }

    @PostMapping("/comments/search")
    public String searchComment(Model model, @RequestParam("checked") String checked, @RequestParam("searchF") String searchF, @RequestParam("searchWord") String searchWord, @RequestParam("orderF") String orderF, @RequestParam("order") String order) {
        model.addAttribute("comments", commentDAO.search(searchF, searchWord, orderF, order, checked));
        model.addAttribute("countNumber", commentDAO.search(searchF, searchWord, orderF, order, checked).size());
        model.addAttribute("searchF", searchF);
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);
        model.addAttribute("checked", checked);
        return "admin/searchComment";
    }
}
