abstract class Room {
    private String type;
    private double price;
    private String amenities;

    public Room(String type, double price, String amenities) {
        this.type = type;
        this.price = price;
        this.amenities = amenities;
    }

    public String getType() { return type; }
    public double getPrice() { return price; }
    public String getAmenities() { return amenities; }

    public abstract void displayDescription();
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 100.0, "Wi-Fi, Single Bed");
    }

    @Override
    public void displayDescription() {
        System.out.println("Compact and cozy, perfect for solo travelers.");
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 150.0, "Wi-Fi, Queen Bed, Mini-bar");
    }

    @Override
    public void displayDescription() {
        System.out.println("Spacious room with a queen-sized bed for couples.");
    }
}

// Concrete Implementation: Suite Room
class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite", 300.0, "Wi-Fi, King Bed, Living Area, Balcony");
    }

    @Override
    public void displayDescription() {
        System.out.println("Luxury suite with premium views and extra space.");
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        System.out.println("--- Hotel Booking System v2.0: Room Initialization ---");

        Room single = new SingleRoom();
        Room doubleRm = new DoubleRoom();
        Room suite = new SuiteRoom();

        int singleAvailability = 5;
        int doubleAvailability = 3;
        int suiteAvailability = 2;

        displayRoomInfo(single, singleAvailability);
        displayRoomInfo(doubleRm, doubleAvailability);
        displayRoomInfo(suite, suiteAvailability);

        System.out.println("------------------------------------------------------");
        System.out.println("System terminated successfully.");
    }

    private static void displayRoomInfo(Room room, int count) {
        System.out.println("\nType: " + room.getType());
        System.out.println("Price: $" + room.getPrice());
        System.out.println("Amenities: " + room.getAmenities());
        System.out.print("Description: ");
        room.displayDescription();
        System.out.println("Available Units: " + count);
    }
}