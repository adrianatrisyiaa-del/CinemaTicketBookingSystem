public class ChildTicket extends Ticket {
    public ChildTicket() {
        super("Child");
        this.price = calculatePrice();
    }

    @Override
    public double calculatePrice() {
        return 10.00; // Contoh harga tiket Child
    }

    @Override
    public String displayTicketInfo() {
        return "Ticket Type: " + ticketType + " | Price: RM " + String.format("%.2f", price);
    }
}
