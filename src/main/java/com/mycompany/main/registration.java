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

public class registration {

    static Scanner scanner = new Scanner(System.in);

    public static void registerUser() {

        System.out.println("===== REGISTER =====");

        String firstName;
        String lastName;
        String username;
        String password;
        String phone;

        System.out.print("Enter First Name: ");
        firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        lastName = scanner.nextLine();

        
        do {

            System.out.println(
                    "\nUsername must:"
            );

            System.out.println(
                    "- Contain an underscore (_)"
            );

            System.out.println(
                    "- Be no more than 5 characters"
            );

            System.out.print(
                    "Enter Username: "
            );

            username = scanner.nextLine();

            if (!(username.contains("_")
                    && username.length() <= 5)) {

                System.out.println(
                        "Invalid username."
                );
            }

        } while (!(username.contains("_")
                && username.length() <= 5));

        
        do {

            System.out.println(
                    "\nPassword must:"
            );

            System.out.println(
                    "- Be at least 8 characters"
            );

            System.out.println(
                    "- Contain a capital letter"
            );

            System.out.println(
                    "- Contain a number"
            );

            System.out.println(
                    "- Contain a special character"
            );

            System.out.print(
                    "Enter Password: "
            );

            password = scanner.nextLine();

            boolean validPassword =
                    password.length() >= 8
                    && password.matches(".*[A-Z].*")
                    && password.matches(".*[0-9].*")
                    && password.matches(".*[!@#$%^&*()].*");

            if (!validPassword) {

                System.out.println(
                        "Invalid password."
                );
            }

            if (validPassword) {
                break;
            }

        } while (true);

        
        do {

            System.out.println(
                    "\nPhone number must:"
            );

            System.out.println(
                    "- Start with +27"
            );

            System.out.println(
                    "- Contain 9 digits after +27"
            );

            System.out.print(
                    "Enter Phone Number: "
            );

            phone = scanner.nextLine();

            if (!phone.matches("^\\+27\\d{9}$")) {

                System.out.println(
                        "Invalid phone number."
                );
            }

        } while (!phone.matches("^\\+27\\d{9}$"));

        User user = new User(
                firstName,
                lastName,
                username,
                password,
                phone
        );

        System.out.println(
                "\nUser registered successfully."
        );

        Login.loginUser(user);
    }
}
