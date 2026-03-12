import java.time.LocalDate;
import java.util.*;

class drivedesh {

    static Scanner sc = new Scanner(System.in);

    // Vehicle names
    static String[] vehicles = {
        "Toyota Fortuner",
        "Toyota Crysta",
        "Kia Carnival",
        "Toyota Vellfire",
        "Swift Dzire"
    };

    // Vehicle prices
    static int[] prices = {
        5000,
        4000,
        6000,
        8000,
        2000
    };

    // Pickup locations
    static String[][] locations = {
        {
            "DriveDesh Hub – RGIA Airport Terminal 2 Pickup Zone, Shamshabad",
            "DriveDesh Hub – Paradise Metro Station Pickup Point, Secunderabad",
            "DriveDesh Hub – Jubilee Hills Check Post, Jubilee Hills",
            "DriveDesh Hub – Park Hyatt Area, Road No.2, Banjara Hills"
        },
        {
            "DriveDesh Hub – RGIA Airport Terminal 2 Pickup Zone, Shamshabad",
            "DriveDesh Hub – Paradise Metro Station Pickup Point, Secunderabad",
            "DriveDesh Hub – Jubilee Hills Check Post, Jubilee Hills",
            "DriveDesh Hub – Forum Mall Parking Area, Kukatpally"
        },
        {
            "DriveDesh Hub – RGIA Airport Terminal 2 Pickup Zone, Shamshabad",
            "DriveDesh Hub – Financial District Circle, Gachibowli",
            "DriveDesh Hub – Jubilee Hills Check Post, Jubilee Hills",
            "DriveDesh Hub – Forum Mall Parking Area, Kukatpally"
        },
        {
            "DriveDesh Hub – RGIA Airport Terminal 2 Pickup Zone, Shamshabad",
            "DriveDesh Hub – Paradise Metro Station Pickup Point, Secunderabad",
            "DriveDesh Hub – Jubilee Hills Check Post, Jubilee Hills",
            "DriveDesh Hub – Park Hyatt Area, Road No.2, Banjara Hills"
        },
        {
            "DriveDesh Hub – RGIA Airport Terminal 2 Pickup Zone, Shamshabad",
            "DriveDesh Hub – Paradise Metro Station Pickup Point, Secunderabad",
            "DriveDesh Hub – KPHB Phase 1 Metro Parking, Kukatpally",
            "DriveDesh Hub – Park Hyatt Area, Road No.2, Banjara Hills"
        }
    };

    // Bubble Sort
    static void sortVehicles() {

        int n = prices.length;

        for(int i = 0; i < n - 1; i++) {

            for(int j = 0; j < n - i - 1; j++) {

                if(prices[j] > prices[j + 1]) {

                    int tempPrice = prices[j];
                    prices[j] = prices[j + 1];
                    prices[j + 1] = tempPrice;

                    String tempVehicle = vehicles[j];
                    vehicles[j] = vehicles[j + 1];
                    vehicles[j + 1] = tempVehicle;

                    String[] tempLoc = locations[j];
                    locations[j] = locations[j + 1];
                    locations[j + 1] = tempLoc;
                }
            }
        }
    }

    // Recursive method to display vehicles
    static void displayVehiclesRecursive(int i) {

        if(i == vehicles.length)
            return;

        System.out.println((i + 1) + ". " + vehicles[i] + " - ₹" + prices[i] + " per day");

        displayVehiclesRecursive(i + 1);
    }

    // Linear Search
    static int searchVehicle(int choice) {

        for(int i = 0; i < vehicles.length; i++) {

            if(i + 1 == choice)
                return i;
        }

        return -1;
    }

    public static void main(String[] args) {

        System.out.println("===== DriveDesh - VEHICLE RENTAL SYSTEM =====\n");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        String phone;

        while(true) {

            System.out.print("Enter Phone Number (10 digits): ");
            phone = sc.nextLine();

            if(phone.matches("\\d{10}"))
                break;

            System.out.println("Invalid Phone Number.");
        }

        String aadhar;

        while(true) {

            System.out.print("Enter Aadhar Number (12 digits): ");
            aadhar = sc.nextLine();

            if(aadhar.matches("\\d{12}"))
                break;

            System.out.println("Invalid Aadhar Number.");
        }

        System.out.println("\nWelcome " + name + " to our Vehicle Rental Service!\n");

        // Sort vehicles
        sortVehicles();

        // Display vehicles using recursion
        System.out.println("Available Vehicles:\n");
        displayVehiclesRecursive(0);

        int choice;
        int index;

        while(true) {

            System.out.print("\nSelect Vehicle (1-5): ");
            choice = sc.nextInt();

            index = searchVehicle(choice);

            if(index != -1)
                break;

            System.out.println("Invalid Choice.");
        }

        sc.nextLine();

        String date;

        while(true) {

            System.out.print("Enter Rent Date (YYYY-MM-DD): ");
            date = sc.nextLine();

            try {

                LocalDate enteredDate = LocalDate.parse(date);
                LocalDate today = LocalDate.now();

                if(enteredDate.getYear() != 2026) {

                    System.out.println("Error: Only dates from the year 2026 are allowed.");
                }
                else if(enteredDate.isBefore(today)) {

                    System.out.println("Error: You cannot choose a past date.");
                }
                else {

                    break;
                }

            } catch(Exception e) {

                System.out.println("Error: Invalid format. Use YYYY-MM-DD.");
            }
        }

        System.out.println("\nAvailable Pickup Locations:");

        for(int i = 0; i < locations[index].length; i++) {

            System.out.println((i + 1) + ". " + locations[index][i]);
        }

        int locChoice;

        while(true) {

            System.out.print("Select Pickup Location: ");
            locChoice = sc.nextInt();

            if(locChoice >= 1 && locChoice <= locations[index].length)
                break;

            System.out.println("Invalid Location.");
        }

        String selectedLocation = locations[index][locChoice - 1];

        sc.nextLine();

        System.out.println("\n===== BOOKING SUMMARY =====");

        System.out.println("Name : " + name);
        System.out.println("Phone : " + phone);
        System.out.println("Aadhar : " + aadhar);
        System.out.println("Vehicle : " + vehicles[index]);
        System.out.println("Price : ₹" + prices[index] + " per day");
        System.out.println("Rent Date : " + date);
        System.out.println("Pickup Location : " + selectedLocation);

        System.out.print("\nConfirm Booking (yes/no): ");
        String confirm = sc.nextLine();

        if(confirm.equalsIgnoreCase("yes")) {

            System.out.println("\nBooking Confirmed!");
            System.out.println("Our team will contact you for further details.");

            System.out.println("\nContact Details:");
            System.out.println("Phone : +91 9876543210");
            System.out.println("Email : support@drivedesh.com");

        } else {

            System.out.println("\nBooking Cancelled.");
        }
    }
}