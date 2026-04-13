public class PricingEngineApp {

    // Pricing logic (USED BY TESTS + MAIN)
    public static double calculateFinalPrice(double price, double discountPercent, double taxPercent) {

        double discountAmount = (price * discountPercent) / 100;
        double priceAfterDiscount = price - discountAmount;

        double taxAmount = (priceAfterDiscount * taxPercent) / 100;

        return priceAfterDiscount + taxAmount;
    }

    // MAIN METHOD (FOR DOCKER / KUBERNETES RUN)
    public static void main(String[] args) {

        double price = 1000;
        double discount = 10;
        double tax = 5;

        double finalPrice = calculateFinalPrice(price, discount, tax);

        System.out.println("===== PRICE ENGINE OUTPUT =====");
        System.out.println("Original Price: " + price);
        System.out.println("Discount: " + discount + "%");
        System.out.println("Tax: " + tax + "%");
        System.out.println("Final Price: " + finalPrice);
    }
}