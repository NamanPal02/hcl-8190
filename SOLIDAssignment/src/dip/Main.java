package dip;

public class Main {

    public static void main(String[] args) {

        NotificationService emailService =
                new NotificationService(new EmailNotifier());

        emailService.notifyUser("Welcome User");

        NotificationService smsService =
                new NotificationService(new SmsNotifier());

        smsService.notifyUser("Welcome User");

        // Testing using FakeNotifier

        FakeNotifier fake = new FakeNotifier();

        NotificationService testService =
                new NotificationService(fake);

        testService.notifyUser("Test Message");

        if ("Test Message".equals(fake.getLastMessage())) {
            System.out.println("Test Passed");
        } else {
            throw new AssertionError("Test Failed");
        }
    }
}