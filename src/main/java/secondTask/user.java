package secondTask;

public class user { //მშობელი კლასი
    protected String userName;  //ხელმისაწვდომია იმავე პაკეტში
    protected String  email;  //ორი პარამეტრი რომელსაც შვილ კლასებში გამოვიყენებთ

    void displayUserInfo (){ // არასტატიკური მეთოდი რომელიც წინადადების გასაერთიანებლად გვჭირდება
        System.out.println("Username" + userName);
        System.out.println("Email" + email);
    }
}

