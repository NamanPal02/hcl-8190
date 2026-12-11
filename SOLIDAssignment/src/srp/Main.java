package srp;

public class Main {
    public static void main(String[] args){
        UserService service = new UserService();

       service.register("user@gmail.com", "abc123");
//        service.register("invalidEmail", "abc123");
    }
}
