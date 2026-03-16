import java.util.*;

class Product {
    String id;
    String name;
    double price;
    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

class Customer {
    String name;
    String email;
    String address;
    public Customer(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }
}

class Order {
    String orderId;
    Customer customer;
    Map<Product, Integer> products = new HashMap<>();
    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }
    public void addProduct(Product p, int quantity) {
        products.put(p, quantity);
    }
}

class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : order.products.entrySet()) {
            total += entry.getKey().price * entry.getValue();
        }
        return total;
    }
}

class OrderRepository {
    public void save(Order order) {
        System.out.println("Đã lưu đơn hàng " + order.orderId);
    }
}

class EmailService {
    public void sendEmail(Customer customer, String orderId) {
        System.out.println("Đã gửi email đến " + customer.email +
                ": Đơn hàng " + orderId + " đã được tạo");
    }
}

public class ss07_bai1 {
    public static void main(String[] args) {
        System.out.println("Tạo sản phẩm: SP01 - Laptop - 15000000, SP02 - Chuột - 300000");
        Product p1 = new Product("SP01", "Laptop", 15000000);
        Product p2 = new Product("SP02", "Chuột", 300000);
        System.out.println("Đã thêm sản phẩm SP01, SP02");
        Customer customer = new Customer("Nguyễn Văn A", "a@example.com", "Hà Nội");
        System.out.println("Đã thêm khách hàng");
        Order order = new Order("ORD001", customer);
        order.addProduct(p1, 1);
        order.addProduct(p2, 2);
        System.out.println("Đơn hàng ORD001 được tạo");
        OrderCalculator calculator = new OrderCalculator();
        System.out.println("Tính tổng tiền");
        double total = calculator.calculateTotal(order);
        System.out.println("Tổng tiền: " + (int) total);
        OrderRepository repo = new OrderRepository();
        System.out.println("Lưu đơn hàng");
        repo.save(order);
        EmailService emailService = new EmailService();
        System.out.println("Gửi email xác nhận");
        emailService.sendEmail(customer, order.orderId);
    }
}