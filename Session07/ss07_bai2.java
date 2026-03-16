interface DiscountStrategy {
    double applyDiscount(double totalAmount);
}

class PercentageDiscount implements DiscountStrategy {
    private double percent;
    public PercentageDiscount(double percent) {
        this.percent = percent;
    }
    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * percent / 100);
    }
}

class FixedDiscount implements DiscountStrategy {
    private double amount;
    public FixedDiscount(double amount) {
        this.amount = amount;
    }
    public double applyDiscount(double totalAmount) {
        return totalAmount - amount;
    }
}

class NoDiscount implements DiscountStrategy {
    public double applyDiscount(double totalAmount) {
        return totalAmount;
    }
}

class HolidayDiscount implements DiscountStrategy {
    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * 15 / 100);
    }
}

class OrderCalculator2 {
    private DiscountStrategy discountStrategy;
    public OrderCalculator2(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }
    public double calculate(double totalAmount) {
        return discountStrategy.applyDiscount(totalAmount);
    }
}

public class ss07_bai2 {
    public static void main(String[] args) {
        double total = 1000000;
        OrderCalculator2 order1 = new OrderCalculator2(new PercentageDiscount(10));
        System.out.println("Số tiền sau giảm: " + (int)order1.calculate(total));
        OrderCalculator2 order2 = new OrderCalculator2(new FixedDiscount(50000));
        System.out.println("Số tiền sau giảm: " + (int)order2.calculate(total));
        OrderCalculator2 order3 = new OrderCalculator2(new NoDiscount());
        System.out.println("Số tiền sau giảm: " + (int)order3.calculate(total));
        OrderCalculator2 order4 = new OrderCalculator2(new HolidayDiscount());
        System.out.println("Số tiền sau giảm: " + (int)order4.calculate(total));
    }
}