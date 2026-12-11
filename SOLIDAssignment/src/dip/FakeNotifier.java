package dip;

public class FakeNotifier implements Notifier {

    private String lastMessage;

    @Override
    public void send(String message) {
        lastMessage = message;
    }

    public String getLastMessage() {
        return lastMessage;
    }
}