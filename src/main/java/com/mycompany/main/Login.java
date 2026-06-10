package com.mycompany.main;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */
import com.mycompany.main.Chat;
import java.util.Scanner;

public class Login {

    static Scanner scanner = new Scanner(System.in);

    public static void loginUser(User user) {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        boolean loginStatus =
                username.equals(user.getUsername())
                && password.equals(user.getPassword());

        System.out.println(
                user.returnLoginStatus(loginStatus)
        );

        if (loginStatus) {

            Chat.startChat();
        }
    }
}
