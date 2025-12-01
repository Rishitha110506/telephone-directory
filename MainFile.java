package TDHashProject;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class MainFile {
    public static final int hashnum = 151; // Use a prime larger than expected max records

    static Scanner scInput = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        System.out.println("Type 1 for Hash Table");
        int a = scInput.nextInt();
        if (a == 1) {
            hash();
        }
    }

    public static void hash() throws Exception {
        TelephoneDb list = new TelephoneDb();

        // Try output_file.csv first, then input_data.csv, otherwise empty
        File input = new File("output_file.csv");
        if (!input.exists()) {
            input = new File("input_data.csv");
        }
        try {
            Scanner sc = new Scanner(input);
            while (sc.hasNextLine()) {
                String str = sc.nextLine();
                String[] array = str.trim().split(",");
                if (array.length >= 3)
                    list.insert(array[0], array[1], array[2]);
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println(input.getName() + " not found, starting with empty hash table.");
        }

        list.printSummary();

        int ch = 0;
        while (ch != 5) {
            System.out.println("\nHash Table Menu");
            System.out.println("1. Insert Telephone Number");
            System.out.println("2. Retrieve required Telephone Number");
            System.out.println("3. Delete a Telephone Number");
            System.out.println("4. Display the Telephone Database");
            System.out.println("5. End Given Program");
            System.out.print("Enter choice from (1-5): ");
            ch = scInput.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("\n Enter your Name: ");
                    String inputName = scInput.next();
                    System.out.println("\n Enter your Address: ");
                    scInput.nextLine(); // consume leftover newline
                    String inputAddr = scInput.nextLine();
                    System.out.println("\n Enter Phone Number: ");
                    String inputNumber = scInput.next();
                    list.insert(inputName, inputAddr, inputNumber);
                    break;

                case 2:
                    System.out.print("\nEnter required Person's name: ");
                    scInput.nextLine(); // consume leftover newline
                    String retrPerson = scInput.nextLine();
                    UserNode retrieved = list.retrieve(retrPerson);
                    if (retrieved == null) {
                        System.out.println("\n" + retrPerson + " does not exist in the Telephone Database");
                    } else {
                        System.out.println(retrieved.name + "'s Address is : " + retrieved.address);
                        System.out.println(retrieved.name + "'s Phone Number is : " + retrieved.number);
                    }
                    break;

                case 3:
                    System.out.print("\n Enter required Person's name: ");
                    String delPerson = scInput.next();
                    UserNode deleted = list.delete(delPerson);
                    if (deleted == null) {
                        System.out.println("\n" + delPerson + " does not exist in the Telephone Database");
                    } else {
                        System.out.println("Deleting " + deleted.name + " Address: " + deleted.address
                                + " Phone number: " + deleted.number);
                    }
                    break;

                case 4:
                    System.out.print("\n Displaying Database \n");
                    list.displayBook();
                    System.out.println("");
                    break;

                case 5:
                    try {
                        list.writeOutput();
                        System.out.println("\n Data has been written to output_file.csv ");
                    } catch (Exception e) {
                        System.out.println("Error writing output file: " + e.getMessage());
                    }
                    break;

                default:
                    System.out.println("Invalid choice, please enter 1-5");
                    break;
            }
        }
    }
}
