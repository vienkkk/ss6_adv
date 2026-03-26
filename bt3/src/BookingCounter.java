class BookingCounter implements Runnable {
    private TicketPool pool;
    private String name;
    private int soldCount = 0;

    public BookingCounter(String name, TicketPool pool) {
        this.name = name;
        this.pool = pool;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            Ticket t = pool.sellTicket();
            if (t != null) {
                soldCount++;
                System.out.println(name + " đã bán vé " + t.getCode());
            }
            try { Thread.sleep(500); } catch (InterruptedException e) { break; }
        }
    }

    public int getSoldCount() { return soldCount; }
}