
public class Teacher {

    private int id;
    private String fullname;
    private String email;
    private String title;

    public Teacher(int id, String fullname, String email, String title) {
        this.id = id;
        this.fullname = fullname;
        this.email = email;
        this.title = title;
    }

    public Teacher() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Teacher [id=" + id + ", fullname=" + fullname + ", email=" + email + ", title=" + title + "]";
    }
}
