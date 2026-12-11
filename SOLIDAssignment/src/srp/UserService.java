package srp;

public class UserService {
    private final Validator validator = new Validator();

    private final UserRepository repository = new UserRepository();

    private final Notifier notifier = new Notifier();

    public void register(String email, String pwd){
        validator.validate(email);

        repository.save(email, pwd);

        notifier.sendEmail(email);
    }
}
