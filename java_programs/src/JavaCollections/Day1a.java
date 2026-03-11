package JavaCollections;

import java.util.*;

public class Day1a {
    public static void main(String[] args) {

        // Create two collections
        Collection<String> foodList1 = new ArrayList<>();
        Collection<String> foodList2 = new ArrayList<>();

        // add()
        foodList1.add("Pizza");
        foodList1.add("Burger");
        foodList1.add("Pasta");
        foodList1.add("Sandwich");
        foodList1.add("Salad");
        System.out.println("foodList1 after add(): " + foodList1);

        // addAll()
        foodList2.add("Fries");
        foodList2.add("Soup");
        foodList1.addAll(foodList2);
        System.out.println("foodList1 after addAll(foodList2): " + foodList1);

        // contains()
        System.out.println("foodList1 contains 'Pizza'? " + foodList1.contains("Pizza"));

        // containsAll()
        System.out.println("foodList1 contains all of foodList2? " + foodList1.containsAll(foodList2));

        // remove()
        foodList1.remove("Salad");
        System.out.println("foodList1 after remove('Salad'): " + foodList1);

        // removeAll()
        foodList1.removeAll(foodList2);
        System.out.println("foodList1 after removeAll(foodList2): " + foodList1);

        // retainAll()
        Collection<String> commonFoods = new ArrayList<>();
        commonFoods.add("Pizza");
        commonFoods.add("Burger");
        commonFoods.add("IceCream");
        foodList1.retainAll(commonFoods);
        System.out.println("foodList1 after retainAll(commonFoods): " + foodList1);

        // size()
        System.out.println("Size of foodList1: " + foodList1.size());

        // isEmpty()
        System.out.println("Is foodList1 empty? " + foodList1.isEmpty());

        // iterator()
        System.out.print("Iterating foodList1: ");
        Iterator<String> iterator = foodList1.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();

        // stream()
        System.out.print("Using stream(): ");
        foodList1.stream().forEach(System.out::println);

        // parallelStream()
        System.out.print("Using parallelStream(): ");
        foodList1.parallelStream().forEach(System.out::println);

        // toArray()
        Object[] foodArray = foodList1.toArray();
        System.out.println("foodList1 converted to array: " + Arrays.toString(foodArray));

        // equals()
        Collection<String> foodList3 = new ArrayList<>(foodList1);
        System.out.println("foodList1 equals foodList3? " + foodList1.equals(foodList3));

        // hashCode()
        System.out.println("HashCode of foodList1: " + foodList1.hashCode());

        // clear()
        foodList1.clear();
        System.out.println("foodList1 after clear(): " + foodList1);
    }
}
