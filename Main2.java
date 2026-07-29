public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Product Name: ");
        String name = sc.nextLine();

        System.out.print("Price: $");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Warranty (years): ");
        int warranty = sc.nextInt();

        ElectronicProduct product = new ElectronicProduct(name, price, category, warranty);

        System.out.println("\nExpected Output");
        product.displayProductDetails();

        sc.close();
    }
}