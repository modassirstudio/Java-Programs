package Revisions;

import java.io.*;
import java.util.Scanner;

class User {
    String username;
    String password;
}

public class signInLogIn {

    public static void registerUser() {
        Scanner scanner = new Scanner(System.in);
        User user = new User();

        System.out.print("Enter username: ");
        user.username = scanner.nextLine();
        System.out.print("Enter password: ");
        user.password = scanner.nextLine();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt", true))) {
            writer.write(user.username + ":" + user.password);
            writer.newLine();
            System.out.println("User registered successfully!");
        } catch (IOException e) {
            System.out.println("An error occurred while registering the user.");
        }
    }

    public static void loginUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        boolean isValid = false;
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                String storedUsername = parts[0];
                String storedPassword = parts[1];

                if (username.equals(storedUsername) && password.equals(storedPassword)) {
                    isValid = true;
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred during login.");
        }

        if (isValid) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Invalid username or password!");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();  // consume the newline

        if (choice == 1) {
            registerUser();
        } else if (choice == 2) {
            loginUser();
        } else {
            System.out.println("Invalid choice!");
        }
    }
}