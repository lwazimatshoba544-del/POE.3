package com.mycompany.main;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

public class Chat {

    static Scanner scanner = new Scanner(System.in);
    static int messageCount = 0;

    static String[] sentMessages = new String[100];
    static String[] storedMessages = new String[100];
    static String[] disregardedMessages = new String[100];
    static String[] messageIDs = new String[100];
    static String[] messageHashes = new String[100];
    static String[] recipients = new String[100];

    static int sentCount = 0;
    static int storedCount = 0;
    static int disregardedCount = 0;

    // Initialize test data
    static {
        initializeTestData();
    }

    public static void initializeTestData() {
        // Test Data Message 1
        addTestMessage("+27834557896", "Did you get the cake?", "Sent");
       
        // Test Data Message 2
        addTestMessage("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored");
       
        // Test Data Message 3
        addTestMessage("+27834484567", "Yohoooo, I am at your gate.", "Disregard");
       
        // Test Data Message 4 - Note: Using recipient field (not developer)
        addTestMessage("0838884567", "It is dinner time!", "Sent");
       
        // Test Data Message 5
        addTestMessage("+27838884567", "Ok, I am leaving without you.", "Stored");
    }

    private static void addTestMessage(String recipient, String message, String flag) {
        String id = generateMessageID();
        String hash = generateMessageHash(id, messageCount, message);
       
        switch (flag) {
            case "Sent":
                sentMessages[sentCount] = message;
                recipients[sentCount] = recipient;
                messageIDs[sentCount] = id;
                messageHashes[sentCount] = hash;
                sentCount++;
                break;
            case "Stored":
                storedMessages[storedCount] = message;
                recipients[storedCount] = recipient;
                messageIDs[storedCount] = id;
                messageHashes[storedCount] = hash;
                storedCount++;
                break;
            case "Disregard":
                disregardedMessages[disregardedCount] = message;
                disregardedCount++;
                break;
        }
        messageCount++;
    }

    public static void startChat() {

        int choice;

        do {

            System.out.println("\n===== QUICKCHAT =====");
            System.out.println("1. Send Message");
            System.out.println("2. Stored Messages");
            System.out.println("3. Quit");

            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    sendMessage();
                    break;

                case 2:
                    storedMessagesMenu();
                    break;

                case 3:
                    System.out.println("Goodbye");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);
    }

    // Add this method to display all messages (for testing)
    public static void displayAllTestMessages() {
        System.out.println("\n===== ALL TEST MESSAGES =====");
       
        System.out.println("\n--- Sent Messages ---");
        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i] != null) {
                System.out.println("Recipient: " + recipients[i]);
                System.out.println("Message: " + sentMessages[i]);
                System.out.println("---");
            }
        }
       
        System.out.println("\n--- Stored Messages ---");
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null) {
                System.out.println("Recipient: " + recipients[i]);
                System.out.println("Message: " + storedMessages[i]);
                System.out.println("---");
            }
        }
       
        System.out.println("\n--- Disregarded Messages ---");
        for (int i = 0; i < disregardedCount; i++) {
            if (disregardedMessages[i] != null) {
                System.out.println("Message: " + disregardedMessages[i]);
                System.out.println("---");
            }
        }
    }

    public static void sendMessage() {

        String recipient;

        do {

            System.out.print("Enter recipient (+27): ");
            recipient = scanner.nextLine();

            if (!recipient.matches("^\\+27\\d{9}$")) {

                System.out.println("Invalid phone number.");
                System.out.println("Phone number must start with +27 followed by 9 digits.");
            }

        } while (!recipient.matches("^\\+27\\d{9}$"));

        System.out.print("Enter message: ");
        String message = scanner.nextLine();

        if (message.length() > 250) {

            System.out.println("Message exceeds 250 characters.");
            return;
        }

        messageCount++;

        String id = generateMessageID();
        String hash = generateMessageHash(id, messageCount, message);

        System.out.println("\nMessage ID: " + id);
        System.out.println("Message Hash: " + hash);

        System.out.println("\n1. Send");
        System.out.println("2. Store");
        System.out.println("3. Disregard");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {

            case 1:

                sentMessages[sentCount] = message;
                recipients[sentCount] = recipient;
                messageIDs[sentCount] = id;
                messageHashes[sentCount] = hash;

                sentCount++;

                System.out.println("Message Sent");
                break;

            case 2:

                storedMessages[storedCount] = message;
                recipients[storedCount] = recipient;
                messageIDs[storedCount] = id;
                messageHashes[storedCount] = hash;

                saveMessageToJSON(recipient, message, id, hash);

                storedCount++;

                System.out.println("Message Stored");
                break;

            case 3:

                disregardedMessages[disregardedCount] = message;
                disregardedCount++;

                System.out.println("Message Disregarded");
                break;

            default:
                System.out.println("Invalid Option");
        }
    }

    public static void storedMessagesMenu() {

        int choice;

        do {

            System.out.println("\n===== STORED MESSAGES =====");
            System.out.println("1. Display Recipients");
            System.out.println("2. Longest Message");
            System.out.println("3. Search By ID");
            System.out.println("4. Search By Recipient");
            System.out.println("5. Delete By Hash");
            System.out.println("6. Full Report");
            System.out.println("7. Display All Test Data"); // New option
            System.out.println("8. Back");

            System.out.print("Choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    displayRecipients();
                    break;

                case 2:
                    longestMessage();
                    break;

                case 3:
                    searchByID();
                    break;

                case 4:
                    searchByRecipient();
                    break;

                case 5:
                    deleteByHash();
                    break;

                case 6:
                    fullReport();
                    break;
                   
                case 7:
                    displayAllTestMessages();
                    break;
            }

        } while (choice != 8);
    }

    public static void displayRecipients() {

        System.out.println("\n--- Stored Message Recipients ---");
        for (int i = 0; i < storedCount; i++) {

            if (storedMessages[i] != null) {

                System.out.println((i+1) + ". " + recipients[i]);
            }
        }
        if (storedCount == 0) {
            System.out.println("No stored messages.");
        }
    }

    public static void longestMessage() {

        String longest = "";
        int longestIndex = -1;

        for (int i = 0; i < storedCount; i++) {

            if (storedMessages[i] != null
                    && storedMessages[i].length() > longest.length()) {

                longest = storedMessages[i];
                longestIndex = i;
            }
        }

        if (longestIndex != -1) {
            System.out.println("Longest Message: " + longest);
            System.out.println("Recipient: " + recipients[longestIndex]);
            System.out.println("Length: " + longest.length() + " characters");
        } else {
            System.out.println("No stored messages found.");
        }
    }

    public static void searchByID() {

        System.out.print("Enter Message ID: ");
        String id = scanner.nextLine();

        boolean found = false;
       
        for (int i = 0; i < storedCount; i++) {

            if (messageIDs[i] != null && messageIDs[i].equals(id)) {

                System.out.println("Recipient: " + recipients[i]);
                System.out.println("Message: " + storedMessages[i]);
                System.out.println("Hash: " + messageHashes[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Message not found.");
        }
    }

    public static void searchByRecipient() {

        System.out.print("Enter Recipient: ");
        String recipient = scanner.nextLine();

        boolean found = false;

        System.out.println("\n--- Messages for " + recipient + " ---");
        for (int i = 0; i < storedCount; i++) {

            if (recipients[i] != null && recipients[i].equals(recipient)) {

                System.out.println("- " + storedMessages[i]);
                found = true;
            }
        }

        if (!found) {

            System.out.println("No messages found for this recipient.");
        }
    }

    public static void deleteByHash() {

        System.out.print("Enter Message Hash: ");
        String hash = scanner.nextLine();

        for (int i = 0; i < storedCount; i++) {

            if (messageHashes[i] != null && messageHashes[i].equals(hash)) {

                storedMessages[i] = null;
                recipients[i] = null;
                messageIDs[i] = null;
                messageHashes[i] = null;

                System.out.println("Message Deleted Successfully");
                return;
            }
        }

        System.out.println("Hash not found.");
    }

    public static void fullReport() {

        System.out.println("\n===== FULL STORED MESSAGES REPORT =====");
        int displayCount = 0;
       
        for (int i = 0; i < storedCount; i++) {

            if (storedMessages[i] != null) {

                System.out.println("\n--- Message " + (displayCount+1) + " ---");
                System.out.println("Recipient: " + recipients[i]);
                System.out.println("Message: " + storedMessages[i]);
                System.out.println("ID: " + messageIDs[i]);
                System.out.println("Hash: " + messageHashes[i]);
                displayCount++;
            }
        }
       
        if (displayCount == 0) {
            System.out.println("No stored messages to display.");
        } else {
            System.out.println("\nTotal stored messages: " + displayCount);
        }
    }

    public static String generateMessageID() {

        Random random = new Random();
        StringBuilder id = new StringBuilder();

        for (int i = 0; i < 10; i++) {

            id.append(random.nextInt(10));
        }

        return id.toString();
    }

    public static String generateMessageHash(String id,
                                             int count,
                                             String message) {

        String[] words = message.split(" ");
       
        if (words.length == 0) {
            return id.substring(0, 2) + ":" + count + ":EMPTY";
        }

        String first = words[0];
        String last = words[words.length - 1];

        return id.substring(0, 2)
                + ":" + count
                + ":" + first.toUpperCase()
                + last.toUpperCase();
    }

    public static void saveMessageToJSON(String recipient,
                                         String message,
                                         String id,
                                         String hash) {

        try {

            File file = new File("messages.json");
            boolean isNewFile = !file.exists();
           
            FileWriter writer = new FileWriter(file, true);
           
            if (!isNewFile) {
                // Add comma if file already has content
                writer.write(",\n");
            } else {
                writer.write("[\n");
            }

            writer.write("  {\n");
            writer.write("    \"recipient\":\"" + recipient + "\",\n");
            writer.write("    \"message\":\"" + message + "\",\n");
            writer.write("    \"messageID\":\"" + id + "\",\n");
            writer.write("    \"messageHash\":\"" + hash + "\"\n");
            writer.write("  }");

            writer.close();
           
            // Add closing bracket after writing all messages
            // This is simplified - in production you'd need better JSON handling

        } catch (IOException e) {

            System.out.println("Error saving message: " + e.getMessage());
        }
    }
}
