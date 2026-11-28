interface MessageSender {
    String send(String message);
}

abstract class BaseMessageSender implements MessageSender {
    private String senderName;

    public BaseMessageSender(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderName() {
        return senderName;
    }
}

class EmailSender extends BaseMessageSender {
    public EmailSender(String senderName) {
        super(senderName);
    }

    @Override
    public String send(String message) {
        return getSenderName() + " gửi Email: " + message;
    }
}

class SmsSender extends BaseMessageSender {
    public SmsSender(String senderName) {
        super(senderName);
    }

    @Override
    public String send(String message) {
        return getSenderName() + " gửi SMS: " + message;
    }
}

class AppSender extends BaseMessageSender {
    public AppSender(String senderName) {
        super(senderName);
    }

    @Override
    public String send(String message) {
        return getSenderName() + " gửi thông báo ứng dụng: " + message;
    }
}