import java.io.*;
import java.util.*;

/**
 * PhoneBook class handles all file operations for managing contacts
 * Uses java.io package for file read/write operations
 */
public class PhoneBook {
    private static final String FILE_NAME = "phone.txt";
    private File file;

    /**
     * Constructor - initializes the phone.txt file
     * Creates the file if it doesn't exist
     */
    public PhoneBook() {
        file = new File(FILE_NAME);
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error creating phone.txt file: " + e.getMessage());
        }
    }

    /**
     * Add a new contact to phone.txt
     * Checks for duplicate phone numbers
     * @param contact The contact to add
     * @return true if successfully added, false if duplicate phone exists
     */
    public boolean addContact(Contact contact) {
        try {
            // Check for duplicate phone number
            if (isPhoneNumberExists(contact.getPhoneNumber())) {
                System.out.println("Error: Phone number " + contact.getPhoneNumber() + " already exists!");
                return false;
            }

            // Append contact to file
            FileWriter fileWriter = new FileWriter(file, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(contact.toString());
            bufferedWriter.newLine();
            bufferedWriter.close();
            fileWriter.close();

            System.out.println("Contact added successfully!");
            return true;

        } catch (IOException e) {
            System.out.println("Error adding contact: " + e.getMessage());
            return false;
        }
    }

    /**
     * Display all contacts from phone.txt
     * Shows formatted list of all contacts
     */
    public void displayAllContacts() {
        try {
            List<Contact> contacts = readAllContacts();

            if (contacts.isEmpty()) {
                System.out.println("\nNo contacts found. Phone book is empty.");
                return;
            }

            System.out.println("\n========== ALL CONTACTS ==========");
            System.out.println(String.format("%-30s | %-15s", "Name", "Phone Number"));
            System.out.println("-".repeat(50));

            for (Contact contact : contacts) {
                System.out.println(String.format("%-30s | %-15s",
                        contact.getName(), contact.getPhoneNumber()));
            }
            System.out.println("==================================\n");

        } catch (Exception e) {
            System.out.println("Error reading contacts: " + e.getMessage());
        }
    }

    /**
     * Search for a contact by name or phone number
     * Performs partial matching for name
     * @param query The search term (name or phone number)
     */
    public void searchContact(String query) {
        try {
            List<Contact> contacts = readAllContacts();
            List<Contact> results = new ArrayList<>();

            // Search for matching contacts (case-insensitive)
            for (Contact contact : contacts) {
                if (contact.getName().toLowerCase().contains(query.toLowerCase()) ||
                    contact.getPhoneNumber().contains(query)) {
                    results.add(contact);
                }
            }

            if (results.isEmpty()) {
                System.out.println("\nNo contacts found matching '" + query + "'");
                return;
            }

            System.out.println("\n========== SEARCH RESULTS ==========");
            System.out.println(String.format("%-30s | %-15s", "Name", "Phone Number"));
            System.out.println("-".repeat(50));

            for (Contact contact : results) {
                System.out.println(String.format("%-30s | %-15s",
                        contact.getName(), contact.getPhoneNumber()));
            }
            System.out.println("====================================\n");

        } catch (Exception e) {
            System.out.println("Error searching contacts: " + e.getMessage());
        }
    }

    /**
     * Delete a contact by exact phone number match
     * Updates the file after deletion
     * @param phoneNumber The phone number of contact to delete
     * @return true if successfully deleted, false if not found
     */
    public boolean deleteContact(String phoneNumber) {
        try {
            List<Contact> contacts = readAllContacts();
            boolean found = false;

            // Remove contact with matching phone number
            for (int i = 0; i < contacts.size(); i++) {
                if (contacts.get(i).getPhoneNumber().equals(phoneNumber)) {
                    System.out.println("Deleting contact: " + contacts.get(i).getName());
                    contacts.remove(i);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Contact with phone number " + phoneNumber + " not found!");
                return false;
            }

            // Rewrite file with updated contacts
            FileWriter fileWriter = new FileWriter(file, false);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            for (Contact contact : contacts) {
                bufferedWriter.write(contact.toString());
                bufferedWriter.newLine();
            }

            bufferedWriter.close();
            fileWriter.close();

            System.out.println("Contact deleted successfully!");
            return true;

        } catch (IOException e) {
            System.out.println("Error deleting contact: " + e.getMessage());
            return false;
        }
    }

    /**
     * Check if a phone number already exists in the phone book
     * @param phoneNumber The phone number to check
     * @return true if phone number exists, false otherwise
     */
    private boolean isPhoneNumberExists(String phoneNumber) {
        try {
            List<Contact> contacts = readAllContacts();
            for (Contact contact : contacts) {
                if (contact.getPhoneNumber().equals(phoneNumber)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Read all contacts from phone.txt
     * @return List of all Contact objects
     * @throws IOException if file cannot be read
     */
    private List<Contact> readAllContacts() throws IOException {
        List<Contact> contacts = new ArrayList<>();

        if (!file.exists()) {
            return contacts;
        }

        FileReader fileReader = new FileReader(file);
        BufferedReader bufferedReader = new BufferedReader(fileReader);

        String line;
        while ((line = bufferedReader.readLine()) != null) {
            if (!line.trim().isEmpty()) {
                Contact contact = Contact.parseFromLine(line);
                if (contact != null) {
                    contacts.add(contact);
                }
            }
        }

        bufferedReader.close();
        fileReader.close();

        return contacts;
    }
}
