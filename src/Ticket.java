import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class Ticket {
    private String ticketId;
    private String customerName;
    private Movie movie;
    private int seats;
    private double totalPrice;
    private Date bookingDate;

    public Ticket(String customerName, Movie movie, int seats) {
        this.ticketId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.customerName = customerName;
        this.movie = movie;
        this.seats = seats;
        this.totalPrice = movie.getPrice() * seats;
        this.bookingDate = new Date();
    }

    // Getters for database persistence
    public String getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Movie getMovie() {
        return movie;
    }

    public int getSeats() {
        return seats;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Date getBookingDate() {
        return bookingDate;
    }

    public String getFormattedReceipt() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append("=====================================\n");
        sb.append("       CINEBOOK PRO TICKET           \n");
        sb.append("=====================================\n");
        sb.append("Ticket ID:   ").append(ticketId).append("\n");
        sb.append("Date:        ").append(sdf.format(bookingDate)).append("\n");
        sb.append("-------------------------------------\n");
        sb.append("Movie:       ").append(movie.getTitle()).append("\n");
        sb.append("Genre:       ").append(movie.getGenre()).append("\n");
        sb.append("Time:        ").append(movie.getTime()).append("\n");
        sb.append("Customer:    ").append(customerName).append("\n");
        sb.append("Seats:       ").append(seats).append("\n");
        sb.append("Price/Seat:  PKR ").append(movie.getPrice()).append("\n");
        sb.append("-------------------------------------\n");
        sb.append("TOTAL PAID:  PKR ").append(String.format("%.2f", totalPrice)).append("\n");
        sb.append("=====================================\n");
        sb.append("    Thank you for watching with us!  \n");
        sb.append("=====================================\n");
        return sb.toString();
    }
}
