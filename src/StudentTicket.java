public class StudentTicket extends Ticket {
    public StudentTicket() {
        super("Student");
        this.price = calculatePrice();
    }

    @Override
    public double calculatePrice() {
        return 12.00; // Contoh harga tiket Student
    }

    @Override
    public String displayTicketInfo() {
        return "Ticket Type: " + ticketType + " | Price: RM " + String.format("%.2f", price);
    }
}
