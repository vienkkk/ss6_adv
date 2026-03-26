//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws InterruptedException {
    TicketPool roomA = new TicketPool("A", 10);
    TicketPool roomB = new TicketPool("B", 10);
    BookingCounter counter1 = new BookingCounter("Quầy 1", roomA);
    BookingCounter counter2 = new BookingCounter("Quầy 2", roomB);
    Thread t1 = new Thread(counter1);
    Thread t2 = new Thread(counter2);
    TicketSupplier supplier = new TicketSupplier(roomA, roomB, 3, 3000, 3);
    Thread tSupplier = new Thread(supplier);
    t1.start();
    t2.start();
    tSupplier.start();
    Thread.sleep(15000);
    t1.interrupt();
    t2.interrupt();
    tSupplier.interrupt();
    t1.join();
    t2.join();
    tSupplier.join();
    System.out.println("Kết thúc chương trình");
    System.out.println("Quầy 1 bán được: " + counter1.getSoldCount() + " vé");
    System.out.println("Quầy 2 bán được: " + counter2.getSoldCount() + " vé");
    System.out.println("Vé còn lại phòng A: " + roomA.remainingTickets());
    System.out.println("Vé còn lại phòng B: " + roomB.remainingTickets());
}
