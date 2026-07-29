import java.util.Scanner;

class ElectronicProduct {
    int warrantyPeriod;

    ElectronicProduct(String productName, double price, String category, int warrantyPeriod) {
        super(productName, price, category);
        this.warrantyPeriod = warrantyPeriod;
    }

    void displayProductDetails() {
        super.displayProductDetails();

        double discount = 0;

        if (price >= 500) {
            discount = price * 0.10;
        }

        double finalPrice = price - discount;

        double deliveryCharge;
        if (finalPrice < 100) {
            deliveryCharge = 10;
        } else {
            deliveryCharge = 0;
        }

        System.out.println("Original Price: $" + price);
        System.out.println("Discount: $" + discount);
        System.out.println("Final Price: $" + finalPrice);
        System.out.println("Warranty: " + warrantyPeriod + " years");

        if (warrantyPeriod >= 2) {
            System.out.println("Free Extended Warranty: Yes");
        } else {
            System.out.println("Free Extended Warranty: No");
        }

        System.out.println("Delivery Charge: $" + deliveryCharge);
    }
}

