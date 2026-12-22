package com.foodapp.util;

public class Validator {

    // 10 digits, 6/7/8/9 la start
    public static boolean isValidPhone(String phone) {
        return phone.matches("[6-9][0-9]{9}");
    }

    // something@something.com
    public static boolean isValidEmail(String email) {
        return email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    }

    // minimum 8, oru capital, oru small, oru number
    public static boolean isValidPassword(String password) {
        return password.matches("(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}");
    }

    // name@bank
    public static boolean isValidUpi(String upiId) {
        return upiId.matches("[A-Za-z0-9._-]+@[A-Za-z]+");
    }
}
