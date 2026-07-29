import java.util.LinkedList;

public class linked_list {
    public static void main(String[] args) {

        LinkedList<String> products = new LinkedList<>();

        products.add("Laptop");
        products.add("Mobile");
        products.add("Headphones");

        System.out.println("Shopping Cart: " + products);

        products.addFirst("Keyboard");

        products.addLast("Mouse");

        System.out.println("After addFirst() and addLast(): " + products);

        System.out.println("First Product: " + products.getFirst());

        System.out.println("Last Product: " + products.getLast());

        products.removeFirst();

        products.removeLast();

        System.out.println("Final Shopping Cart: " + products);
    }
}