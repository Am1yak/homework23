package org.example;

public class Main {
    public static void main(String[] args) {
           String password = PasswordGenerator.generatePassword(5);
           System.out.println("Generated password via lib: " + password);
        }
    }