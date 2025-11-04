package main;

// Import các lớp từ các package khác.
import models.Advisor;
import models.Student;
import models.Teacher;
import systems.KLTN;
import systems.ListSortable;

/**
 * Lớp Main để chạy chương trình.
 */
public class Main {
    public static void main(String[] args) {
        // Khởi tạo các đối tượng
        Student sv1 = new Student("Nguyen Van A", "SV001", "a.nv@student.edu.vn");
        Student sv2 = new Student("Tran Thi B", "SV002", "b.tt@student.edu.vn");
        Student sv3 = new Student("Le Van C", "SV003", "c.lv@student.edu.vn");

        Teacher gv1 = new Teacher("GS.TS. Nguyen Van X", "GV001", "x.nv@teacher.edu.vn", "Giáo sư");
        Advisor adv1 = new Advisor("Mr. John Doe", "john.doe@company.com");

        // Khởi tạo các đối tượng Khoá luận
        KLTN<Student, Teacher> kltn1 = new KLTN<>(sv1, gv1, "Xây dựng hệ thống E-commerce");
        KLTN<Student, Advisor> kltn2 = new KLTN<>(sv2, adv1, "Phân tích dữ liệu lớn với Spark");
        KLTN<Student, Teacher> kltn3 = new KLTN<>(sv3, gv1, "Ứng dụng AI trong chẩn đoán y tế");

        // Khởi tạo danh sách KLTN
        ListSortable<KLTN<?, ?>> dsKLTN = new ListSortable<>();

        // Thêm khoá luận vào danh sách
        dsKLTN.add(kltn1);
        dsKLTN.add(kltn2);
        dsKLTN.add(kltn3);

        // Gọi phương thức print() để sắp xếp và in ra
        dsKLTN.print();
    }
}