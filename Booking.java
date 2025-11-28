class TicketBooking {
    private int tickets = 1;

    public synchronized void bookTicket(String customer) {
        if (tickets > 0) {
            System.out.println(customer + " booked the ticket.");
            tickets--;
        } else {
            System.out.println(customer + " booking failed! No tickets left.");
        }
    }
}

class CustomerThread extends Thread {
    TicketBooking booking;
    String customerName;

    CustomerThread(TicketBooking booking, String customerName) {
        this.booking = booking;
        this.customerName = customerName;
    }

    public void run() {
        booking.bookTicket(customerName);
    }
}

public class Booking {
    public static void main(String[] args) {
        TicketBooking booking = new TicketBooking();

        CustomerThread t1 = new CustomerThread(booking, "Customer 1");
        CustomerThread t2 = new CustomerThread(booking, "Customer 2");

        t1.start();
        t2.start();
    }
}
