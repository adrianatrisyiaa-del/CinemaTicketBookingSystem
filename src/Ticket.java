public abstract class Ticket {
    protected String ticketType;
    protected double price;

    public Ticket(String ticketType) {
        this.ticketType = ticketType;
    }

    // Abstract methods (Polymorphism)
    public abstract double calculatePrice();
    public abstract String displayTicketInfo();

    public String getTicketType() {
        return ticketType;
    }

    public double getPrice() {
        return price;
    }
}