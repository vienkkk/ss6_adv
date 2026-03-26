public class TicketPool {
    private java.util.Queue<Ticket> tickets = new java.util.LinkedList<>();

    public TicketPool(String prefix, int count) {
        for (int i = 1; i <= count; i++) {
            tickets.add(new Ticket(prefix + "-" + String.format("%03d", i)));
        }
    }

    public Ticket getTicket() {
        return tickets.poll();
    }

    public void returnTicket(Ticket t) {
        if (t != null) tickets.add(t);
    }

    public boolean isEmpty() {
        return tickets.isEmpty();
    }
}
