package test1.java;


import java.util.Scanner;

class Plant {

    int plantId;
    String plantName;
    String plantType;
    double price;
    boolean availabilityStatus;

    Plant(int plantId, String plantName, String plantType,
          double price, boolean availabilityStatus) {

        this.plantId = plantId;
        this.plantName = plantName;
        this.plantType = plantType;
        this.price = price;
        this.availabilityStatus = availabilityStatus;
    }

    void displayDetails() {

        System.out.println("Plant ID: " + plantId);
        System.out.println("Plant Name: " + plantName);
        System.out.println("Plant Type: " + plantType);
        System.out.println("Price: " + price);
        System.out.println("Availability: " +
                (availabilityStatus ? "Available" : "Not Available"));
    }
}

public class PlantNursery {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Plant[] plants = new Plant[100];
        int count = 0;
        int choice;

        do {

            System.out.println("\n--- Plant Nursery Management System ---");
            System.out.println("1. Add Plant");
            System.out.println("2. Display Plant Details");
            System.out.println("3. Search Plant");
            System.out.println("4. Sell Plant");
            System.out.println("5. Return Plant");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:

                if (count == 100) {
                    System.out.println("Nursery is full!");
                    break;
                }

                System.out.print("Enter Plant ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Plant Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Plant Type: ");
                String type = sc.nextLine();

                System.out.print("Enter Price: ");
                double price = sc.nextDouble();

                plants[count] = new Plant(id, name, type, price, true);
                count++;

                System.out.println("Plant added successfully!");
                break;

            case 2:

                if (count == 0) {
                    System.out.println("No plants available!");
                }

                for (int i = 0; i < count; i++) {
                    plants[i].displayDetails();
                    System.out.println("--------------------");
                }
                break;

            case 3:

                System.out.print("Enter Plant ID to search: ");
                int searchId = sc.nextInt();

                boolean found = false;

                for (int i = 0; i < count; i++) {

                    if (plants[i].plantId == searchId) {
                        plants[i].displayDetails();
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Plant not found!");
                }
                break;

            case 4:

                System.out.print("Enter Plant ID to sell: ");
                int sellId = sc.nextInt();

                boolean sold = false;

                for (int i = 0; i < count; i++) {

                    if (plants[i].plantId == sellId &&
                            plants[i].availabilityStatus) {

                        plants[i].availabilityStatus = false;
                        System.out.println("Plant sold successfully!");
                        sold = true;
                        break;
                    }
                }

                if (!sold) {
                    System.out.println("Plant not available!");
                }
                break;

            case 5:

                System.out.print("Enter Plant ID to return: ");
                int returnId = sc.nextInt();

                boolean returned = false;

                for (int i = 0; i < count; i++) {

                    if (plants[i].plantId == returnId &&
                            !plants[i].availabilityStatus) {

                        plants[i].availabilityStatus = true;
                        System.out.println("Plant returned successfully!");
                        returned = true;
                        break;
                    }
                }

                if (!returned) {
                    System.out.println("Plant cannot be returned!");
                }
                break;

            case 6:

                System.out.println("Thank you for using Plant Nursery Management System!");
                break;

            default:

                System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}