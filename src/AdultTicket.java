public class AdultTicket extends Ticket {
    public AdultTicket() {
        super("Adult");
        this.price = calculatePrice();
    }

    @Override
    public double calculatePrice() {
        return 18.00; // Contoh harga tiket Adult
    }

    @Override
    public String displayTicketInfo() {
        return "Ticket Type: " + ticketType + " | Price: RM " + String.format("%.2f", price);
    }
}