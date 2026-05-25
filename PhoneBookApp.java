import java.util.Scanner;

/**
 * PhoneBookApp - Main application for the Phone Book system
 * Provides a console-based menu interface for managing contacts
 * 
 * Features:
 * 1. Add Contact - Save name and phone number to phone.txt
 * 2. View All Contacts - Display all saved contacts
 * 3. Search Contact - Find contacts by name or phone number
 * 4. Delete Contact - Remove a contact from phone book
 * 5. Exit - Quit the application
 * 
 * Uses java.io for file operations (no external libraries or databases)
 */
public class PhoneBookApp {
    private static PhoneBook phoneBook;
    private static Scanner scanner;

    /**
     * Main method - Entry point of the application
     * Initializes the phone book and starts the menu loop
     */
    public static void main(String[] args) {
        phoneBook = new PhoneBook();
        scanner = new Scanner(System.in);

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║     SIMPLE PHONE BOOK APPLICATION   ║");
        System.out.println("╚════════════════════════════════════╝\n");

        boolean running = true;
        while (running) {
            displayMenu();
            String choice = getUserInput("Enter your choice: ");

            switch (choice) {
                case "1":
                    addNewContact();
                    break;
                case "2":
                    phoneBook.displayAllContacts();
                    break;
                case "3":
                    searchContact();
                    break;
                case "4":
                    deleteContact();
                    break;
                case "5":
                    System.out.println("\nThank you for using Phone Book App. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice! Please enter 1-5.\n");
            }
        }

        scanner.close();
    }

    /**
     * Display the main menu options
     */
    private static void displayMenu() {
        System.out.println("========== MAIN MENU ==========");
        System.out.println("1. Add Contact");
        System.out.println("2. View All Contacts");
        System.out.println("3. Search Contact");
        System.out.println("4. Delete Contact");
        System.out.println("5. Exit");
        System.out.println("==============================\n");
    }

    /**
     * Add a new contact to the phone book
     * Validates input and prevents duplicate phone numbers
     */
    private static void addNewContact() {
        System.out.println("\n========== ADD NEW CONTACT ==========");

        // Get name input
        String name = getUserInput("Enter contact name: ").trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty!\n");
            return;
        }

        // Get phone number input
        String phoneNumber = getUserInput("Enter phone number: ").trim();
        if (!isValidPhoneNumber(phoneNumber)) {
            System.out.println("Error: Invalid phone number! Must contain at least 7 digits.\n");
            return;
        }

        // Create and add contact
        Contact contact = new Contact(name, phoneNumber);
        phoneBook.addContact(contact);
        System.out.println();
    }

    /**
     * Search for a contact by name or phone number
     * Supports partial name matching
     */
    private static void searchContact() {
        System.out.println("\n========== SEARCH CONTACT ==========");

        String query = getUserInput("Enter name or phone number to search: ").trim();
        if (query.isEmpty()) {
            System.out.println("Error: Search query cannot be empty!\n");
            return;
        }

        phoneBook.searchContact(query);
    }

    /**
     * Delete a contact from the phone book
     * Requires exact phone number match
     */
    private static void deleteContact() {
        System.out.println("\n========== DELETE CONTACT ==========");

        String phoneNumber = getUserInput("Enter phone number of contact to delete: ").trim();
        if (phoneNumber.isEmpty()) {
            System.out.println("Error: Phone number cannot be empty!\n");
            return;
        }

        // Confirmation before deletion
        String confirm = getUserInput("Are you sure? (yes/no): ").trim().toLowerCase();
        if (confirm.equals("yes") || confirm.equals("y")) {
            phoneBook.deleteContact(phoneNumber);
        } else {
            System.out.println("Deletion cancelled.\n");
        }
        System.out.println();
    }

    /**
     * Get user input from console
     * @param prompt The message to display to user
     * @return The user's input as a string
     */
    private static String getUserInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Validate phone number format
     * Basic validation: must contain at least 7 digits
     * @param phoneNumber The phone number to validate
     * @return true if valid, false otherwise
     */
    private static boolean isValidPhoneNumber(String phoneNumber) {
        // Count digits in phone number
        int digitCount = 0;
        for (char c : phoneNumber.toCharArray()) {
            if (Character.isDigit(c)) {
                digitCount++;
            }
        }
        return digitCount >= 7;
    }
}
