public class PaymentService {

    // Process payment for reservation
    public boolean processPayment(Reservation reservation, double amount) {

        System.out.println("Processing payment...");
        System.out.println("Guest: " + reservation.getGuestName());
        System.out.println("Room Type: " + reservation.getRoomType());
        System.out.println("Amount: ₹" + amount);

        // Simulate success
        System.out.println("Payment Successful!");

        return true;
    }
}