package systems;

// Import các lớp từ package models
import models.Student;
import models.Supervisor;

/**
 * Lớp tổng quát KLTN
 */
public class KLTN<T extends Student, V extends Supervisor> implements Comparable<KLTN<?, ?>> {
    private T student;
    private V supervisor;
    private String thesisName; // Tên khoá luận

    public KLTN(T student, V supervisor, String thesisName) {
        this.student = student;
        this.supervisor = supervisor;
        this.thesisName = thesisName;
    }

    public T getStudent() { return student; }
    public V getSupervisor() { return supervisor; }
    public String getThesisName() { return thesisName; }

    /**
     * Phương thức so sánh để sắp xếp.
     * Sắp xếp dựa trên thesisName (theo thứ tự A-Z).
     */
    @Override
    public int compareTo(KLTN<?, ?> other) {
        return this.thesisName.compareTo(other.getThesisName());
    }

    /**
     * Ghi đè phương thức toString() để in ra thông tin đẹp hơn.
     */
    @Override
    public String toString() {
        return String.format(
                "KLTN: %s\n  > SV: %s (%s)\n  > HD: %s (%s)\n",
                thesisName,
                student.getFullname(),
                student.getEmail(),
                supervisor.getFullname(),
                supervisor.getEmail()
        );
    }
}