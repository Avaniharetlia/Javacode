class TicketBooking {     private int totalTickets = 5;     public synchronized void bookTicket(String user, int tickets) {         if (tickets <= totalTickets) { 
            System.out.println(user + " booked " + tickets + " ticket(s).");             totalTickets -= tickets; 
            System.out.println("Tickets left: " + totalTickets); 
        } else { 
            System.out.println(user + " tried to book " + tickets + " tickets. Not enough available!"); 
        } 
    } 
} 
class UserThread extends Thread {     private TicketBooking booking;     private String user;     private int tickets; 
    public UserThread(TicketBooking booking, String user, int tickets) {         this.booking = booking;         this.user = user;         this.tickets = tickets; 
    } 
 
    public void run() {         booking.bookTicket(user, tickets);     } 
} 
public class MovieTicketApp { 
    public static void main(String[] args) { 
        TicketBooking booking = new TicketBooking(); 
        UserThread u1 = new UserThread(booking, "User1", 2); 
        UserThread u2 = new UserThread(booking, "User2", 3); 
        UserThread u3 = new UserThread(booking, "User3", 2); 
        u1.start();         u2.start();         u3.start(); 
    } 
} 

