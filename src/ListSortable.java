
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
//để định nghĩa E có thể so sánh được thì nó phải được extend từ lớp Comparabl;e , có hàm compareTo(Other)

public class ListSortable<E extends Comparable<E>> {

    public void sortList(List<E> llist) {
        Collections.sort(llist, new Comparator<E>() {
            @Override
            public int compare(E o1, E o2) {
                // TODO Auto-generated method stub
                return o1.compareTo(o2);//trả về âm thì o1 -> đứng trước o2 , trả về dương thì o1 đứng sau o2 
            }
        });
    }
}
