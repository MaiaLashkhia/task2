package org.example;

public class Main {
    public static void main(String[] args) {

        User object1 = new User(); // ობიექტი შეიქმნა, რადგან მეთოდები არასტატიკურია
        object1.setUsername("maiko");
        object1.setPassword("pasiko1234");
        object1.setAge(25);
        object1.validateUser();

        User object2 = new User();
        object2.setUsername("");
        object2.setPassword("123");
        object2.setAge(16);
        object2.validateUser();
    }
}