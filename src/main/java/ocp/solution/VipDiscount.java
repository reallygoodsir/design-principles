package ocp.solution;

public class VipDiscount implements DiscountStrategy {
    public double calculate(double amount) {
        return amount * 0.3;
    }
}
