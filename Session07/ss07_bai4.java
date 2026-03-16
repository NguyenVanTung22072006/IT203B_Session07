import java.util.*;

class Order4 {
    String id;
    public Order4(String id) {
        this.id = id;
    }
}

interface OrderRepository4 {
    void save(Order4 order4);
    List<Order4> findAll();
}

class FileOrderRepository implements OrderRepository4 {
    public void save(Order4 order4) {
        System.out.println("Lưu đơn hàng vào file: " + order4.id);
    }
    public List<Order4> findAll() {
        return new ArrayList<>();
    }
}

class DatabaseOrderRepository implements OrderRepository4 {
    public void save(Order4 order4) {
        System.out.println("Lưu đơn hàng vào database: " + order4.id);
    }
    public List<Order4> findAll() {
        return new ArrayList<>();
    }
}

interface NotificationService {
    void send(String message, String recipient);
}

class EmailService4 implements NotificationService {
    public void send(String message, String recipient) {
        System.out.println("Gửi email: " + message);
    }
}

class SMSNotification implements NotificationService {
    public void send(String message, String recipient) {
        System.out.println("Gửi SMS: " + message);
    }
}

class OrderService {
    private OrderRepository4 orderRepository4;
    private NotificationService notificationService;
    public OrderService(OrderRepository4 orderRepository4, NotificationService notificationService) {
        this.orderRepository4 = orderRepository4;
        this.notificationService = notificationService;
    }
    public void createOrder(Order4 order4) {
        orderRepository4.save(order4);
        notificationService.send("Đơn hàng " + order4.id + " đã được tạo", "customer");
    }
}

public class ss07_bai4 {
    public static void main(String[] args) {
        OrderRepository4 repo1 = new FileOrderRepository();
        NotificationService notify1 = new EmailService4();
        OrderService service1 = new OrderService(repo1, notify1);
        Order4 order1 = new Order4("ORD001");
        service1.createOrder(order1);
        System.out.println();
        OrderRepository4 repo2 = new DatabaseOrderRepository();
        NotificationService notify2 = new SMSNotification();
        OrderService service2 = new OrderService(repo2, notify2);
        Order4 order2 = new Order4("ORD002");
        service2.createOrder(order2);
    }
}