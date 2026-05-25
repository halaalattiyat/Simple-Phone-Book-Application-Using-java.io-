/**
 * Contact class represents a single phone contact
 * Stores name and phone number information
 */
public class Contact {
    private String name;
    private String phoneNumber;

    /**
     * Constructor to create a new Contact
     * @param name The contact's name
     * @param phoneNumber The contact's phone number
     */
    public Contact(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    /**
     * Get the contact's name
     * @return The name
     */
    public String getName() {
        return name;
    }

    /**
     * Get the contact's phone number
     * @return The phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Convert contact to string format for file storage
     * Format: Name - Phone Number
     * @return Formatted contact string
     */
    @Override
    public String toString() {
        return name + " - " + phoneNumber;
    }

    /**
     * Parse a contact from file format string
     * @param line The line from phone.txt in format "Name - Phone"
     * @return A Contact object, or null if format is invalid
     */
    public static Contact parseFromLine(String line) {
        if (line == null || !line.contains(" - ")) {
            return null;
        }
        String[] parts = line.split(" - ", 2);
        if (parts.length == 2) {
            return new Contact(parts[0].trim(), parts[1].trim());
        }
        return null;
    }
}
