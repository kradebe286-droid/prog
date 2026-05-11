package com.mycompany.prog;

public class Login {
    
    public boolean checkUsername(String username) {
        // Must contain '_' and be max 5 characters
        return username.contains("_") && username.length() <= 5;
    }
    
    public boolean checkPassword(String password) {
        // Must be 8+ chars, contain upper, lower, digit, special char
        if (password.length() < 8) return false;
        
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if ("!@$%&*()_+<>?".indexOf(c) >= 0) hasSpecial = true;
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }
    
    public boolean checkPhone(String phone) {
        // Must start with +27 and be exactly 12 characters
        return phone.startsWith("+27") && phone.length() == 12;
    }
    
    public boolean loginUser(String username, String password, String storedUser, String storedPass) {
        // Check if input matches stored credentials
        return username.equals(storedUser) && password.equals(storedPass);
    }
}