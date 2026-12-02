package secondTask;

public class Main {   // არც მშობელი არც შვილი იმავე პაკეტში არსებული კლასი რომელიც იყენებს უკვე შექმნილ ცვლადებს
    static void main(String[] args) {

        admin object1 = new admin();  // ობიექტის შექმნა


        object1.userName = "maiko";    //ობიექტს მიენჭა მნიშვნელობები
        object1.email = "maiko@gmail.com"; //იუზერიდან მოდის ინფორაცია

        object1.deleteUser("paso");  //იუზერი რომლის წაშლასაც ცდილობს
        object1.displayUserInfo();
        object1.deleteUser("");


    }
}
