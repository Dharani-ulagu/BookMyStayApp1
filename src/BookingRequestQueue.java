import java.util.Queue;
import java.util.LinkedList;

public class BookingRequestQueue {

    // Queue to store booking requests
    private Queue<Reservation> requestQueue;

    // Constructor - initialize queue
    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    // Add a booking request to the queue
    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
    }

    // Get and remove next request (FIFO)
    public Reservation getNextRequest() {
        return requestQueue.poll();
    }

    // Check if queue has pending requests
    public boolean hasPendingRequests() {
        return !requestQueue.isEmpty();
    }

    // Get current queue size (extra method for your commit)
    public int getQueueSize() {
        return requestQueue.size();
    }
}