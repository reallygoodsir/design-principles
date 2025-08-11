package ocp.solution;

public class Main {
    public static void main(String[] args) {
        DiscountCalculator calculator1 = new DiscountCalculator(new RegularDiscount());
        System.out.println("Regular: " + calculator1.calculateDiscount(100));

        DiscountCalculator calculator2 = new DiscountCalculator(new VipDiscount());
        System.out.println("VIP: " + calculator2.calculateDiscount(100));
    }
}
