package models;

/**
 * Lớp Student (Sinh viên).
 */
public class Student implements Person {
    private String fullname;
    private String ID;
    private String email;

    public Student(String fullname, String ID, String email) {
        this.fullname = fullname;
        this.ID = ID;
        this.email = email;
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
}