package models;

/**
 * Lớp Teacher (Giảng viên).
 */
public class Teacher implements Supervisor {
    private String fullname;
    private String ID;
    private String email;
    private String title;

    public Teacher(String fullname, String ID, String email, String title) {
        this.fullname = fullname;
        this.ID = ID;
        this.email = email;
        this.title = title;
    }

    @Override
    public String getFullname() {
        return fullname;
    }

    @Override
    public String getEmail() {
        return email;
    }

    public String getID() {
        return ID;
    }

    public String getTitle() {
        return title;
    }
}