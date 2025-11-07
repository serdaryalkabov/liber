package tm.yalkabov.liber.models;

import java.util.Objects;

public class Book {
    private int id;
    private int tkmid;
    private int engid;
    private int ruid;
    private String title;
    private int author1;
    private int author2;
    private int author3;
    private int publisher;
    private int genre1;
    private int genre2;
    private int genre3;
    private int downloads;
    private String pdfpath;
    private String epubpath;
    private String fb2path;
    private String isbn;
    private int year;
    private String tkmannotation;
    private String ruannotation;
    private String engannotation;

    public String getImgpath() {
        return imgpath;
    }

    public void setImgpath(String imgpath) {
        this.imgpath = imgpath;
    }

    private String imgpath;

    public Book() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return id == book.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return Integer.toString(this.id);
    }

    public Book(int tkmid, int engid, int ruid, String title, int author1, int author2, int author3, int publisher, int genre1, int genre2, int genre3, int downloads, String pdfpath, String epubpath, String fb2path, String isbn, int year, String tkmannotation, String ruannotation, String engannotation) {
        this.tkmid = tkmid;
        this.engid = engid;
        this.ruid = ruid;
        this.title = title;
        this.author1 = author1;
        this.author2 = author2;
        this.author3 = author3;
        this.publisher = publisher;
        this.genre1 = genre1;
        this.genre2 = genre2;
        this.genre3 = genre3;
        this.downloads = downloads;
        this.pdfpath = pdfpath;
        this.epubpath = epubpath;
        this.fb2path = fb2path;
        this.isbn = isbn;
        this.year = year;
        this.tkmannotation = tkmannotation;
        this.ruannotation = ruannotation;
        this.engannotation = engannotation;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTkmid() {
        return tkmid;
    }

    public void setTkmid(int tkmid) {
        this.tkmid = tkmid;
    }

    public int getEngid() {
        return engid;
    }

    public void setEngid(int engid) {
        this.engid = engid;
    }

    public int getRuid() {
        return ruid;
    }

    public void setRuid(int ruid) {
        this.ruid = ruid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAuthor1() {
        return author1;
    }

    public void setAuthor1(int author1) {
        this.author1 = author1;
    }

    public int getAuthor2() {
        return author2;
    }

    public void setAuthor2(int author2) {
        this.author2 = author2;
    }

    public int getAuthor3() {
        return author3;
    }

    public void setAuthor3(int author3) {
        this.author3 = author3;
    }

    public int getPublisher() {
        return publisher;
    }

    public void setPublisher(int publisher) {
        this.publisher = publisher;
    }

    public int getGenre1() {
        return genre1;
    }

    public void setGenre1(int genre1) {
        this.genre1 = genre1;
    }

    public int getGenre2() {
        return genre2;
    }

    public void setGenre2(int genre2) {
        this.genre2 = genre2;
    }

    public int getGenre3() {
        return genre3;
    }

    public void setGenre3(int genre3) {
        this.genre3 = genre3;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    public String getPdfpath() {
        return pdfpath;
    }

    public void setPdfpath(String pdfpath) {
        this.pdfpath = pdfpath;
    }

    public String getEpubpath() {
        return epubpath;
    }

    public void setEpubpath(String epubpath) {
        this.epubpath = epubpath;
    }

    public String getFb2path() {
        return fb2path;
    }

    public void setFb2path(String fb2path) {
        this.fb2path = fb2path;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getTkmannotation() {
        return tkmannotation;
    }

    public void setTkmannotation(String tkmannotation) {
        this.tkmannotation = tkmannotation;
    }

    public String getRuannotation() {
        return ruannotation;
    }

    public void setRuannotation(String ruannotation) {
        this.ruannotation = ruannotation;
    }

    public String getEngannotation() {
        return engannotation;
    }

    public void setEngannotation(String engannotation) {
        this.engannotation = engannotation;
    }
}
