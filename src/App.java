
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void printList(List<?> llist) {
        llist.forEach(item -> System.out.println(item));
    }

    public static void main(String[] args) throws Exception {
        ListSortable helper = new ListSortable<>();
        List<KLTN> llist = new ArrayList<>();
        llist.add(new KLTN<>(new Student(2402, "Huy", "huy@gmail.com"), new Advisor("Minh DUc", "duc@gmail.com"), "FrontEnd"));
        llist.add(new KLTN<>(new Student(2403, "Duc", "duc@gmail.com"), new Advisor("Huy", "huy@gmail.com"), "BackEnd"));
        llist.add(new KLTN<>(new Student(2404, "Bay", "7@gmail.com"), new Advisor("t1", "f@gmail.com"), "DevOps"));
        helper.sortList(llist);
        printList(llist);
    }
}
