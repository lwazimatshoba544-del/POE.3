/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Student
 */

package com.mycompany.main;

public class User {

    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String phoneNumber;

    public User(String firstName, String lastName,
                String username, String password,
                String phoneNumber) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {

        return username;
    }

    public String getPassword() {

        return password;
    }

    
    public boolean checkUsername() {

        return username.contains("_")
                && username.length() <= 5;
    }

 
    public boolean checkPasswordComplexity() {

        return password.length() >= 8
                && password.matches(".*[A-Z].*")
                && password.matches(".*[0-9].*")
                && password.matches(".*[!@#$%^&*()].*");
    }

  
    public boolean checkPhoneNumber() {

        return phoneNumber.matches("^\\+27\\d{9}$");
    }

   
    public String registerUser() {

        if (!checkUsername()) {

            return "Username is incorrectly formatted.";
        }

        if (!checkPasswordComplexity()) {

            return "Password does not meet complexity requirements.";
        }

        if (!checkPhoneNumber()) {

            return "Phone number incorrectly formatted.";
        }

        return "User registered successfully.";
    }

   
    public String returnLoginStatus(boolean status) {

        if (status) {

            return "Login successful. Welcome "
                    + firstName + " " + lastName;
        } else {

            return "Login failed.";
        }
    }
}
