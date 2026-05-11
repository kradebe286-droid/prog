package com.mycompany.prog;

import java.util.Scanner;

public class Prog {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login login = new Login();
        
        String username = "";
        String password = "";
        String phone = "";
        
        System.out.println("=== REGISTRATION ===");
        
        // Username validation
        while (true) {
            System.out.print("Enter username (must contain '_' and max 5 chars): ");
            username = input.nextLine();
            if (login.checkUsername(username)) {
                System.out.println("✅ Username successfully captured");
                break;
            } else {
                System.out.println("❌ Invalid: must contain '_' and be max 5 characters");
            }
        }
        
        // Password validation
        while (true) {
            System.out.print("Enter password (8+ chars, upper, lower, digit, special): ");
            password = input.nextLine();
            if (login.checkPassword(password)) {
                System.out.println("✅ Password successfully captured");
                break;
            } else {
                System.out.println("❌ Invalid: must be 8+ chars with uppercase, lowercase, digit, and special char");
            }
        }
        
        // Phone validation
        while (true) {
            System.out.print("Enter phone (+27 followed by 10 digits): ");
            phone = input.nextLine();
            if (login.checkPhone(phone)) {
                System.out.println("✅ Phone number successfully captured");
                break;
            } else {
                System.out.println("❌ Invalid: must start with +27 and be exactly 12 characters");
            }
        }
        
        System.out.println("\n=== LOGIN ===");
        System.out.print("Enter username: ");
        String loginUser = input.nextLine();
        
        System.out.print("Enter password: ");
        String loginPass = input.nextLine();
        
        // Login check
        if (login.loginUser(loginUser, loginPass, username, password)) {
            System.out.println("🎉 Login Successful!");
        } else {
            System.out.println("❌ Login failed - incorrect username or password");
        }
        
        input.close();
    }
}
    
            
  
        







