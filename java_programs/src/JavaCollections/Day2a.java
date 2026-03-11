package JavaCollections;

import java.util.*;

public class Day2a {
    public static void getCart(String customerName, List<String> cart) {
        System.out.println();
        System.out.println("Customer: " + customerName);
        System.out.print("[ ");
        for (int i = 0; i < cart.size(); i++) {

            System.out.print(cart.get(i) + ", ");
        }
        System.out.print("]");
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        List<String> cart = new ArrayList<>();

        System.out.print("Enter number of mobile brands to add: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mobile brand (e.g., Apple, Samsung, Oppo, Realme): ");
            String brand = sc.nextLine();
            cart.add(brand);
        }

        getCart(customerName, cart);

        System.out.print("Enter index to update (0-based): ");
        int index = sc.nextInt();
        sc.nextLine();

        if (index >= 0 && index < cart.size()) {
            System.out.print("Enter new brand name: ");
            String newBrand = sc.nextLine();
            cart.set(index, newBrand);
            System.out.println("Brand updated successfully.");
        } else {
            System.out.println("Invalid index!");
        }
        getCart(customerName, cart);

        System.out.print("Enter brand name to remove: ");
        String removeBrand = sc.nextLine();

        boolean isRemoved = cart.remove(removeBrand);

        if (isRemoved) {
            System.out.println(removeBrand + " removed successfully.");
        } else {
            System.out.println(removeBrand + " not found in cart.");
        }
        getCart(customerName, cart);
    }
}
