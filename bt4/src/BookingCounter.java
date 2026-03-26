class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool roomA;
    private TicketPool roomB;
    private int soldCount = 0;

    public BookingCounter(String counterName, TicketPool roomA, TicketPool roomB) {
        this.counterName = counterName;
        this.roomA = roomA;
        this.roomB = roomB;
    }

    @Override
    public void run() {
        java.util.Random rand = new java.util.Random();
        while (!roomA.isEmpty() || !roomB.isEmpty()) {
            TicketPool chosen = rand.nextBoolean() ? roomA : roomB;
            if (chosen.isEmpty()) {
                chosen = (chosen == roomA) ? roomB : roomA;
            }
            Ticket t = chosen.sellTicket();
            if (t != null) {
                soldCount++;
                System.out.println(counterName + " đã bán vé " + t.getTicketId());
            }
            try { Thread.sleep(200); } catch (InterruptedException e) {}
        }
    }

    public int getSoldCount() { return soldCount; }
}