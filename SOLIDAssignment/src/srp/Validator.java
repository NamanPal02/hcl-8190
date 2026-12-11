package srp;

public class Validator {
    public void validate(String email){
        if(!email.contains("@")){
            throw new RuntimeException();
        }
    }
}
