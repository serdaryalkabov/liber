package tm.yalkabov.liber.models;

public class Author {
    private int id;
    private String tkmName;
    private String engName;
    private String ruName;

    public Author(String tkmName, String engName, String ruName) {
        this.tkmName = tkmName;
        this.engName = engName;
        this.ruName = ruName;
    }

    @Override
    public String toString() {
        return "Author{" +
                "tkmName='" + tkmName + '\'' +
                ", engName='" + engName + '\'' +
                ", ruName='" + ruName + '\'' +
                '}';
    }

    public Author() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTkmName() {
        return tkmName;
    }

    public void setTkmName(String tkmName) {
        this.tkmName = tkmName;
    }

    public String getEngName() {
        return engName;
    }

    public void setEngName(String engName) {
        this.engName = engName;
    }

    public String getRuName() {
        return ruName;
    }

    public void setRuName(String ruName) {
        this.ruName = ruName;
    }
}
