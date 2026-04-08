public class UseCasePayment {

    public static void main(String[] args) {

        System.out.println("=== Payment Use Case ===");

        // Create reservation
        Reservation reservation = new Reservation("Dharani", "Suite");

        // Create payment service
        PaymentService paymentService = new PaymentService();

        // Process payment
        boolean success = paymentService.processPayment(reservation, 5000.0);

        if (success) {
            System.out.println("Booking Confirmed!");
        } else {
            System.out.println("Payment Failed!");
        }
    }
}