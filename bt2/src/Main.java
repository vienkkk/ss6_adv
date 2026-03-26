//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws InterruptedException {
    TicketPool roomA = new TicketPool("A", 2);
    TicketPool roomB = new TicketPool("B", 5);
    Thread counter1 = new Thread(new BookingCounter("Quầy 1", roomA), "Quầy 1");
    Thread counter2 = new Thread(new BookingCounter("Quầy 2", roomB), "Quầy 2");
    counter1.start();
    counter2.start();
    Thread.sleep(3000);
    roomA.addTickets("A", 3);

}
