//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    TicketPool roomA = new TicketPool("A", 2);
    TicketPool roomB = new TicketPool("B", 2);

    BookingCounter counter1 = new BookingCounter("Quầy 1", roomA, roomB);
    BookingCounter counter2 = new BookingCounter("Quầy 2", roomA, roomB);

    Thread t1 = new Thread(() -> counter1.sellComboDeadlock(true));
    Thread t2 = new Thread(() -> counter2.sellComboDeadlock(false));

    t1.start();
    t2.start();

}
