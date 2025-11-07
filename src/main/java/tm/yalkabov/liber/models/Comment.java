package tm.yalkabov.liber.models;

import java.sql.Date;

public class Comment {
    private int id;

    private int bookid;
    private String fname;
    private String sname;
    private String email;
    private String pw;
    private String lang;
    private String comm;
    private Date dt;

    public Date getDt() {
        return dt;
    }

    public void setDt(Date dt) {
        this.dt = dt;
    }

    public Comment() {}

    public Comment(int bookid, String fname, String sname, String email, String pw, String comm, String lang) {
        this.bookid = bookid;
        this.fname = fname;
        this.sname = sname;
        this.email = email;
        this.pw = pw;
        this.comm = comm;
        this.lang = lang;
    }

    public String getLang() {
        return lang;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getBookid() {
        return bookid;
    }

    public void setBookid(int bookid) {
        this.bookid = bookid;
    }

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPw() {
        return pw;
    }

    public void setPw(String pw) {
        this.pw = pw;
    }

    public String getComm() {
        return comm;
    }

    public void setComm(String comm) {
        this.comm = comm;
    }
}
