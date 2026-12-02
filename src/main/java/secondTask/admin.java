package secondTask;

public class admin extends user {//იუზერის შვილი
    void deleteUser (String username){
        if (username.isEmpty()){
            System.out.println("User Delete" +  username); // შვილს აქვს დამატებით წაშლის უფლება

        }else {
            System.out.println("invalid Username");
        }

    }
}

