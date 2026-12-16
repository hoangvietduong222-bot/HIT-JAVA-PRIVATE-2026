

public class Main {
    public static void notifyUser(MessageSender sender, String message) {
        System.out.println(sender.send(message));
    }

    public static void main(String[] args) {
        notifyUser(new EmailSender("HitShop"), "Đơn hàng đã được tạo");
        notifyUser(new SmsSender("HitShop"), "Đơn hàng đã được tạo");
        notifyUser(new AppSender("HitShop"), "Đơn hàng đã được tạo");
    }
}