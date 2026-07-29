import java.util.Scanner;

interface RideBooking {
    void bookRide();
}

interface Payment {
    void payFare();
}

class CabService implements RideBooking, Payment {
    String pickup, destination, cabType;
    double fare;

    CabService(String pickup, String destination, String cabType, double fare) {
        this.pickup = pickup;
        this.destination = destination;
        this.cabType = cabType;
        this.fare = fare;
    }

    public void bookRide() {
        System.out.println("\nRide Booked Successfully!");
        System.out.println("Pickup: " + pickup);
        System.out.println("Destination: " + destination);
        System.out.println("Cab Type: " + cabType);
    }

    public void payFare() {
        System.out.println("Fare Amount: Rs:" + fare);
        System.out.println("Payment Status: Pending");
    }
}

public class cabbooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Pickup Location: ");
        String pickup = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter Cab Type: ");
        String cabType = sc.nextLine();

        System.out.print("Enter Fare Amount: ");
        double fare = sc.nextDouble();

        CabService cab = new CabService(pickup, destination, cabType, fare);

        cab.bookRide();
        cab.payFare();

        sc.close();
    }
}