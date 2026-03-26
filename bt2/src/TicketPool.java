class TicketPool {
    private java.util.Queue<Ticket> tickets = new java.util.LinkedList<>();

    public TicketPool(String prefix, int count) {
        for (int i = 1; i <= count; i++) {
            tickets.add(new Ticket(prefix + "-" + String.format("%03d", i)));
        }
    }

    public synchronized Ticket sellTicket() {
        while (tickets.isEmpty()) {
            try {
                System.out.println(Thread.currentThread().getName()
                        + ": Hết vé, đang chờ...");
                wait(); // chờ đến khi có notifyAll
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        return tickets.poll();
    }

    // Nhà cung cấp thêm vé
    public synchronized void addTickets(String prefix, int count) {
        int start = tickets.size() + 1;
        for (int i = 0; i < count; i++) {
            tickets.add(new Ticket(prefix + "-" + String.format("%03d", start + i)));
        }
        System.out.println("Nhà cung cấp: Đã thêm " + count + " vé vào phòng " + prefix);
        notifyAll(); // đánh thức tất cả quầy đang chờ
    }
}