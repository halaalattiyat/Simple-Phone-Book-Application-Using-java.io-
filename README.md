# Simple Phone Book Application

## Overview
A simple console-based Phone Book application written in Java using only the `java.io` package for file operations. This application allows users to manage phone contacts persistently stored in a `phone.txt` file.

## Features

### Core Features
1. **Add Contact** - Add a new contact with name and phone number
   - Validates phone number (minimum 7 digits)
   - Prevents duplicate phone numbers
   
2. **View All Contacts** - Display all saved contacts in a formatted table
   - Shows name and phone number for each contact
   
3. **Search Contact** - Search by name or phone number
   - Case-insensitive name search with partial matching
   - Exact phone number matching
   
4. **Delete Contact** - Remove a contact from the phone book
   - Requires confirmation before deletion
   - Updates the file after deletion
   
5. **Exit** - Safely close the application

### Technical Highlights
- **Uses only java.io package**: File, FileWriter, BufferedWriter, FileReader, BufferedReader
- **No external libraries or databases**
- **Persistent storage** in `phone.txt`
- **Error handling** for file operations and invalid input
- **Well-commented code** explaining each function
- **Input validation** for phone numbers and empty fields

## Project Structure

```
┌─ PhoneBookApp.java    (Main application with menu system)
├─ PhoneBook.java       (File operations and business logic)
├─ Contact.java         (Contact data model)
├─ phone.txt            (Sample data file)
└─ README.md            (This file)
```

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command line/terminal access

### Step 1: Navigate to the project directory
```bash
cd c:\Users\44hal\OneDrive\Desktop\java\sess10
```

### Step 2: Compile the Java files
```bash
javac PhoneBookApp.java PhoneBook.java Contact.java
```

### Step 3: Run the application
```bash
java PhoneBookApp
```

## Usage Example

```
╔════════════════════════════════════╗
║     SIMPLE PHONE BOOK APPLICATION   ║
╚════════════════════════════════════╝

========== MAIN MENU ==========
1. Add Contact
2. View All Contacts
3. Search Contact
4. Delete Contact
5. Exit
==============================

Enter your choice: 1

========== ADD NEW CONTACT ==========
Enter contact name: Alice Johnson
Enter phone number: 08765432109
Contact added successfully!
```

## File Format

The `phone.txt` file stores contacts in a simple format:
```
Name - Phone Number
John Doe - 08123456789
Jane Smith - 08234567890
```

Each contact is on a separate line with the format: `Name - Phone Number`

## Sample Data

The `phone.txt` file comes with 5 sample contacts:
- John Doe - 08123456789
- Jane Smith - 08234567890
- Robert Johnson - 08345678901
- Sarah Williams - 08456789012
- Michael Brown - 08567890123

Feel free to delete these and add your own contacts!

## Class Documentation

### Contact.java
- `Contact(String name, String phoneNumber)` - Create a new contact
- `getName()` - Get contact name
- `getPhoneNumber()` - Get contact phone number
- `toString()` - Convert contact to file format
- `parseFromLine(String line)` - Parse contact from file line

### PhoneBook.java
- `addContact(Contact)` - Add a new contact (with duplicate check)
- `displayAllContacts()` - Show all contacts in formatted table
- `searchContact(String)` - Search by name or phone
- `deleteContact(String)` - Delete contact by phone number
- `readAllContacts()` - Read all contacts from file
- `isPhoneNumberExists(String)` - Check for duplicate phone numbers

### PhoneBookApp.java
- `main(String[])` - Entry point of application
- `displayMenu()` - Show menu options
- `addNewContact()` - Handle add contact user flow
- `searchContact()` - Handle search user flow
- `deleteContact()` - Handle delete user flow
- `getUserInput(String)` - Get input from user
- `isValidPhoneNumber(String)` - Validate phone number format

## Error Handling

The application handles:
- **File not found** - Creates phone.txt if it doesn't exist
- **Invalid input** - Validates names and phone numbers
- **Duplicate phone numbers** - Prevents adding same phone twice
- **Empty fields** - Requires non-empty name and phone number
- **I/O Exceptions** - Catches and displays error messages

## Bonus Features Implemented

✅ Prevent duplicate phone numbers
✅ Format output neatly with tables
✅ Comprehensive error handling
✅ Input validation
✅ Detailed code comments
✅ Confirmation before deletion

## Future Enhancements

Possible improvements for advanced versions:
- Sort contacts alphabetically
- Export contacts to CSV
- Import contacts from external file
- Edit existing contacts
- Add email and address fields
- Category/Group contacts
- Backup and restore functionality

## License
This is an educational project. Feel free to use and modify as needed.

## Author
Created for Simple Java Programming Assignment (Session 10)
