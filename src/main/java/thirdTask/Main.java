package thirdTask;

public class Main {
    public static void main(String[] args) {
        Admin admin = new Admin();
        admin.username = "Salome";

        System.out.println("Username: " + admin.username);
        admin.displayRole();
        admin.checkAccess();
    }
}