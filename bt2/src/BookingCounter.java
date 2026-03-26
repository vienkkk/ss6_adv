class BookingCounter implements Runnable {
    private TicketPool pool;
    private String name;

    public BookingCounter(String name, TicketPool pool) {
        this.name = name;
        this.pool = pool;
    }

    @Override
    public void run() {
        while (true) {
            Ticket t = pool.sellTicket(); // tự xử lý chờ
            if (t != null) {
                System.out.println(name + " bán vé " + t.getCode());
                try { Thread.sleep(200); } catch (InterruptedException e) {}
            }
        }
    }
}