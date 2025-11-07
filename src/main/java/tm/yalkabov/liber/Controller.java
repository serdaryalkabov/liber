package tm.yalkabov.liber;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import tm.yalkabov.liber.dao.*;
import tm.yalkabov.liber.models.Book;
import tm.yalkabov.liber.models.Comment;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author Neil Alishev
 */
@org.springframework.stereotype.Controller
public class Controller {
    private final BookDAO bookDAO;
    private final AuthorDAO authorDAO;
    private final CommentDAO commentDAO;
    private final GenreDAO genreDAO;
    private final PublisherDAO publisherDAO;

    public Controller(BookDAO bookDAO, AuthorDAO authorDAO, CommentDAO commentDAO, GenreDAO genreDAO, PublisherDAO publisherDAO) {
        this.bookDAO = bookDAO;
        this.authorDAO = authorDAO;
        this.commentDAO = commentDAO;
        this.genreDAO = genreDAO;
        this.publisherDAO = publisherDAO;
    }

    @Autowired


    @GetMapping("/hello-world")
    public String sayHello() {
        return "hello_world";
    }

    @GetMapping("/{lang}/books/{id}")
    public String book(@PathVariable("lang") String lang, @PathVariable("id") int id, Model model, @RequestParam(value = "success", required = false) String success) {
        model.addAttribute("book", bookDAO.get(id));
        List<Book> similarBooks= new ArrayList<>();
        switch(lang) {
            case "tkm":
                similarBooks= bookDAO.search(bookDAO.get(id).getTitle(), "downloads", "DESC", "on", "off", "off");
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "on", "off", "off", bookDAO.get(id).getAuthor1()));
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "on", "off", "off", bookDAO.get(id).getAuthor2()));
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "on", "off", "off", bookDAO.get(id).getAuthor3()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "on", "off", "off", bookDAO.get(id).getGenre1()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "on", "off", "off", bookDAO.get(id).getGenre2()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "on", "off", "off", bookDAO.get(id).getGenre3()));
                break;
            case "eng":
                similarBooks = bookDAO.search(bookDAO.get(id).getTitle(), "downloads", "DESC", "on", "off", "off");
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "off", "on", "off", bookDAO.get(id).getAuthor1()));
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "off", "on", "off", bookDAO.get(id).getAuthor2()));
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "off", "on", "off", bookDAO.get(id).getAuthor3()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "off", "on", "off", bookDAO.get(id).getGenre1()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "off", "on", "off", bookDAO.get(id).getGenre2()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "off", "on", "off", bookDAO.get(id).getGenre3()));
                break;
            case "ru":
                similarBooks = bookDAO.search(bookDAO.get(id).getTitle(), "downloads", "DESC", "on", "off", "off");
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "off", "off", "on", bookDAO.get(id).getAuthor1()));
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "off", "off", "on", bookDAO.get(id).getAuthor2()));
                similarBooks.addAll(bookDAO.searchWithAuthor("", "downloads", "DESC", "off", "off", "on", bookDAO.get(id).getAuthor3()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "off", "off", "on", bookDAO.get(id).getGenre1()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "off", "off", "on", bookDAO.get(id).getGenre2()));
                similarBooks.addAll(bookDAO.searchWithGenre("", "downloads", "DESC", "off", "off", "on", bookDAO.get(id).getGenre3()));
                break;
        }

        similarBooks = similarBooks.stream().distinct().collect(Collectors.toList());
        Book book1 = new Book();
        book1.setId(id);
        similarBooks.remove(book1);
        System.out.println(similarBooks);

        model.addAttribute("similarBooks", similarBooks);
        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("publisherDAO", publisherDAO);
        model.addAttribute("genreDAO", genreDAO);
        model.addAttribute("lang", lang);
        model.addAttribute("comments", commentDAO.getFromBookId(id, lang));
        model.addAttribute("success", success);


        String page = "tkm/book";
        switch(lang) {
            case "eng":
                page="eng/book";
                break;
            case "ru":
                page="ru/book";
                break;
            case "tkm":
                page="tkm/book";
                break;
        }
        return page;
    }

//    @GetMapping("/{lang}/category")
//    public String category(@PathVariable("lang") String lang) {
//        String page = "tkm/category";
//        switch(lang) {
//            case "eng":
//                page="eng/category";
//                break;
//            case "ru":
//                page="ru/category";
//                break;
//            case "tkm":
//                page="tkm/category";
//                break;
//        }
//        return page;
//    }

    @GetMapping("/{lang}/catalogue")
    public String catalogue(@PathVariable("lang") String lang) {
        String page = "tkm/catalogue";
        switch(lang) {
            case "eng":
                page="eng/catalogue";
                break;
            case "ru":
                page="ru/catalogue";
                break;
            case "tkm":
                page="tkm/catalogue";
                break;
        }
        return page;
    }

    @GetMapping("/{lang}")
    public String index(@PathVariable("lang") String lang, Model model) {
        String page = "tkm/index";
        model.addAttribute("adBooks", bookDAO.search("", "downloads", "DESC LIMIT 4", "on", "on", "on"));
        model.addAttribute("mdBooks", bookDAO.search("", "id", "DESC, downloads ASC LIMIT 12", "on", "off", "off"));
        model.addAttribute("newBooks", bookDAO.search("", "id", "DESC LIMIT 12", "on", "on", "on"));
        model.addAttribute("fBooks", bookDAO.search("", "downloads", "DESC, id DESC LIMIT 12", "off", "on", "on"));
        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("genreDAO", genreDAO);
        switch(lang) {
            case "eng":
                page="eng/index";
                break;
            case "ru":
                page="ru/index";
                break;
            case "tkm":
                page="tkm/index";
                break;
        }
        return page;
    }

    @GetMapping("/{lang}/profileSet")
    public String profileSet(@PathVariable("lang") String lang) {
        return "eng/profileSet";
    }

//    @GetMapping("/{lang}/search")
//    public String search(@PathVariable("lang") String lang) {
//        String page = "tkm/search";
//        switch(lang) {
//            case "eng":
//                page="eng/search";
//                break;
//            case "ru":
//                page="ru/search";
//                break;
//            case "tkm":
//                page="tkm/search";
//                break;
//        }
//        return page;
//    }

    @GetMapping("/{lang}/signup")
    public String signup(@PathVariable("lang") String lang) {
        return "tkm/signup";
    }

    @GetMapping("/{lang}/commentAccepted")
    public String commentAccepted(@PathVariable("lang") String lang) {
        return lang + "/commentSent";
    }

    @PostMapping("/addComment")
    public String addComment(@RequestParam("lang") String lang, @RequestParam("bookid") int bookid, @RequestParam("fname") String fname, @RequestParam("sname") String sname,
                             @RequestParam("email") String email, @RequestParam("pw") String pw, @RequestParam("comm") String comm, Model model) {
        Comment comment = new Comment(bookid, fname, sname, email, pw, comm, lang);
        commentDAO.save(comment);
        model.addAttribute("comment", comment);
        return "redirect:/" + lang + "/books/" + bookid + "?success=y";
    }

    @PostMapping("/download/{id}")
    public void getFile(@RequestParam("format") String format, @PathVariable("id") int id, HttpServletResponse response, HttpSession httpSession) {
        String path = httpSession.getServletContext().getRealPath("/");
        bookDAO.increaseDownload(id);
        File dlFile = new File(path + "resources\\books\\" + bookDAO.get(id).getPdfpath());
        switch(format) {
            case "pdf":
                dlFile=new File(path + "resources\\books\\" + bookDAO.get(id).getPdfpath());
                break;
            case "epub":
                dlFile=new File(path + "resources\\books\\" + bookDAO.get(id).getEpubpath());
                break;
            case "fb2":
                dlFile=new File(path + "resources\\books\\" + bookDAO.get(id).getFb2path());
                break;
        }

        try {
            response.setContentType("application/pdf");
            response.setHeader("Content-disposition", "attachment; filename="+ dlFile.getName());
            InputStream inputStream = new FileInputStream(dlFile);
            IOUtils.copy(inputStream, response.getOutputStream());
            response.flushBuffer();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//    @GetMapping("/{lang}/search")
//    public String searchPage(@PathVariable("lang") String lang, Model model) {
//        model.addAttribute("books", "");
//        model.addAttribute("countNumber", "");
//        model.addAttribute("searchWord", "");
//        model.addAttribute("orderF", "");
//        model.addAttribute("order", "");
//        model.addAttribute("tkm", "");
//        model.addAttribute("eng", "");
//        model.addAttribute("ru", "");
//        model.addAttribute("authorDAO", "");
//        return lang + "/search";
//    }

    @PostMapping("/{lang}/search")
    public String searchBook(Model model, @PathVariable("lang") String lang, @RequestParam("searchWord") String searchWord, @RequestParam("orderF") String orderF, @RequestParam("order") String order, @RequestParam(value = "tkm", required = false) String tkm, @RequestParam(value = "eng", required = false) String eng, @RequestParam(value = "ru", required = false) String ru) {
        if (tkm == null) {
            tkm="off";
        }if (eng == null) {
            eng="off";
        }if (ru == null) {
            ru="off";
        }
        model.addAttribute("books", bookDAO.search(searchWord, orderF, order, tkm, eng, ru));
        model.addAttribute("countNumber", bookDAO.search(searchWord, orderF, order, tkm, eng, ru).size());
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);
        model.addAttribute("tkm", tkm);
        model.addAttribute("eng", eng);
        model.addAttribute("ru", ru);
        model.addAttribute("authorDAO", authorDAO);
        return lang + "/search";
    }

    @GetMapping("/{lang}/{category}/{value}")
    public String category(@PathVariable("lang") String lang, @PathVariable("category")String category, @PathVariable("value") int value, Model model) {
        switch(category) {
            case "publisher":
                model.addAttribute("books", bookDAO.searchWithPublisher("", "id", "DESC", "on", "on", "on", value));
                model.addAttribute("countNumber", bookDAO.searchWithPublisher("", "id", "DESC", "on", "on", "on", value).size());
                break;
            case "genre":
                model.addAttribute("books", bookDAO.searchWithGenre("", "id", "DESC", "on", "on", "on", value));
                model.addAttribute("countNumber", bookDAO.searchWithGenre("", "id", "DESC", "on", "on", "on", value).size());
                break;
            case "author":
                model.addAttribute("books", bookDAO.searchWithAuthor("", "id", "DESC", "on", "on", "on", value));
                model.addAttribute("countNumber", bookDAO.searchWithAuthor("", "id", "DESC", "on", "on", "on", value).size());
                break;
            case "language":
                switch(value) {
                    case 1:
                        model.addAttribute("books", bookDAO.search("", "id", "DESC", "on", "off", "off"));
                        break;
                    case 2:
                        model.addAttribute("books", bookDAO.search("", "id", "DESC", "off", "on", "off"));
                        break;
                    case 3:
                        model.addAttribute("books", bookDAO.search("", "id", "DESC", "off", "off", "on"));
                        break;
                }
        }
        model.addAttribute("searchWord", "");
        model.addAttribute("orderF", "title");
        model.addAttribute("order", "ASC");
        model.addAttribute("tkm", "on");
        model.addAttribute("eng", "on");
        model.addAttribute("ru", "on");

        model.addAttribute("value", value);
        model.addAttribute("category", category);

        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("publisherDAO", publisherDAO);
        model.addAttribute("genreDAO", genreDAO);
        return lang + "/category";
    }

    @PostMapping("/{lang}/{category}/{value}")
    public String categorySearchef(@RequestParam(value = "tkm", required = false) String tkm, @RequestParam(value = "eng", required = false) String eng, @RequestParam(value = "ru", required = false) String ru, @RequestParam(value = "searchWord", required = false) String searchWord, @RequestParam("orderF") String orderF, @RequestParam("order") String order, @PathVariable("lang") String lang, @PathVariable("category")String category, @PathVariable("value") int value, Model model) {
        if (tkm == null) {
            tkm="off";
        }if (eng == null) {
            eng="off";
        }if (ru == null) {
            ru="off";
        }
        switch(category) {
            case "publisher":
                model.addAttribute("books", bookDAO.searchWithPublisher(searchWord, orderF, order, tkm, eng, ru, value));
                model.addAttribute("countNumber", bookDAO.searchWithPublisher(searchWord, orderF, order, tkm, eng, ru, value).size());
                break;
            case "genre":
                model.addAttribute("books", bookDAO.searchWithGenre(searchWord, orderF, order, tkm, eng, ru, value));
                model.addAttribute("countNumber", bookDAO.searchWithGenre(searchWord, orderF, order, tkm, eng, ru, value).size());
                break;
            case "author":
                model.addAttribute("books", bookDAO.searchWithAuthor(searchWord, orderF, order, tkm, eng, ru, value));
                model.addAttribute("countNumber", bookDAO.searchWithAuthor(searchWord, orderF, order, tkm, eng, ru, value).size());
                break;
        }
        model.addAttribute("searchWord", searchWord);
        model.addAttribute("orderF", orderF);
        model.addAttribute("order", order);


        model.addAttribute("tkm", tkm);
        model.addAttribute("eng", eng);
        model.addAttribute("ru", ru);

        model.addAttribute("value", value);
        model.addAttribute("category", category);

        model.addAttribute("authorDAO", authorDAO);
        model.addAttribute("publisherDAO", publisherDAO);
        model.addAttribute("genreDAO", genreDAO);
        return lang + "/category";
    }
}
