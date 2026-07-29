class Product {
    String productName;
    double price;
    String category;

    Product(String productName, double price, String category) {
        this.productName = productName;
        this.price = price;
        this.category = category;
    }

    void displayProductDetails() {
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
    }
}
