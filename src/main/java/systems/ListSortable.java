package systems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Lớp ListSortable (Danh sách có thể sắp xếp).
 */
public class ListSortable<E extends Comparable<? super E>> {
    private List<E> list;

    public ListSortable() {
        this.list = new ArrayList<>();
    }

    /**
     * Thêm một phần tử vào danh sách.
     */
    public void add(E element) {
        this.list.add(element);
    }

    /**
     * Sắp xếp và in danh sách.
     */
    public void print() {
        // Sắp xếp danh sách
        Collections.sort(this.list);

        // In kết quả
        System.out.println("====== DANH SÁCH KLTN (Sorted) ======");
        for (E element : this.list) {
            System.out.println(element);
        }
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
    }
}