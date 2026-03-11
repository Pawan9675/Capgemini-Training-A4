import java.util.*;
import java.util.function.Predicate;

public class PredicateExample {
    static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(101);
        list.add(109);
        list.add(210);
        Predicate<Integer> p = n -> n > 100;
        list.removeIf(p);

        System.out.println(list);
    }
}
