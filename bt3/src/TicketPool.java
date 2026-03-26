public class TicketPool {
    private java.util.Queue<Ticket> tickets = new java.util.LinkedList<>();
    private String prefix;
    private int nextId = 1;

    public TicketPool(String prefix, int count) {
        this.prefix = prefix;
        for (int i = 1; i <= count; i++) {
            tickets.add(new Ticket(prefix + "-" + String.format("%03d", i)));
            nextId++;
        }
    }

    public synchronized Ticket sellTicket() {
        if (tickets.isEmpty()) return null;
        return tickets.poll();
    }

    public synchronized void addTickets(int count) {
        for (int i = 0; i < count; i++) {
            tickets.add(new Ticket(prefix + "-" + String.format("%03d", nextId++)));
        }
        System.out.println("Nhà cung cấp: Đã thêm " + count + " vé vào phòng " + prefix);
    }

    public synchronized int remainingTickets() {
        return tickets.size();
    }

}
