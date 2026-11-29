package org.example;

public class User {

    private String username;
    private String password;
    private int age;

    // setter მეთოდები: პარამეტრის სახელი ველისგან განსხვავებულია, ამიტომ this არ გვჭირდება
    public void setUsername(String name) {
        username = name;
    }

    public void setPassword(String pass) {
        password = pass;
    }

    public void setAge(int years) {
        age = years;
    }

    // არასტატიკური მეთოდი, გამოსაძახებლად საჭიროა ობიექტის შექმნა
    public void validateUser() {
        if (!username.isEmpty() && password.length() >= 8 && age >= 18) {
            System.out.println("User validation passed");
        } else {
            System.out.println("User validation failed");
        }
    }
}