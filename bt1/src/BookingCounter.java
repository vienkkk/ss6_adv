class BookingCounter {
    private TicketPool roomA;
    private TicketPool roomB;
    private String name;

    public BookingCounter(String name, TicketPool a, TicketPool b) {
        this.name = name;
        this.roomA = a;
        this.roomB = b;
    }

    public boolean sellComboDeadlock(boolean lockAFirst) {
        if (lockAFirst) {
            synchronized (roomA) {
                System.out.println(name + ": Đã khóa roomA");
                Ticket ticketA = roomA.getTicket();
                if (ticketA == null) {
                    System.out.println(name + ": Hết vé phòng A, thất bại");
                    return false;
                }
                System.out.println(name + ": Đã lấy " + ticketA.getCode());
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (roomB) {
                    System.out.println(name + ": Đã khóa roomB");
                    Ticket ticketB = roomB.getTicket();
                    if (ticketB == null) {
                        roomA.returnTicket(ticketA);
                        System.out.println(name + ": Hết vé phòng B, trả lại vé A");
                        return false;
                    }
                    System.out.println(name + ": Bán combo thành công: "
                            + ticketA.getCode() + " & " + ticketB.getCode());
                    return true;
                }
            }
        } else {
            synchronized (roomB) {
                System.out.println(name + ": Đã khóa roomB");
                Ticket ticketB = roomB.getTicket();
                if (ticketB == null) {
                    System.out.println(name + ": Hết vé phòng B, thất bại");
                    return false;
                }
                System.out.println(name + ": Đã lấy " + ticketB.getCode());
                try { Thread.sleep(100); } catch (InterruptedException e) {}

                synchronized (roomA) {
                    System.out.println(name + ": Đã khóa roomA");
                    Ticket ticketA = roomA.getTicket();
                    if (ticketA == null) {
                        roomB.returnTicket(ticketB);
                        System.out.println(name + ": Hết vé phòng A, trả lại vé B");
                        return false;
                    }
                    System.out.println(name + ": Bán combo thành công: "
                            + ticketA.getCode() + " & " + ticketB.getCode());
                    return true;
                }
            }
        }
    }

    // Phiên bản phòng chống deadlock (luôn khóa A trước rồi B)
    public boolean sellComboSafe() {
        synchronized (roomA) {
            synchronized (roomB) {
                Ticket ticketA = roomA.getTicket();
                Ticket ticketB = roomB.getTicket();

                if (ticketA != null && ticketB != null) {
                    System.out.println(name + ": Bán combo thành công: "
                            + ticketA.getCode() + " & " + ticketB.getCode());
                    return true;
                } else {
                    if (ticketA != null) roomA.returnTicket(ticketA);
                    if (ticketB != null) roomB.returnTicket(ticketB);
                    System.out.println(name + ": Bán combo thất bại");
                    return false;
                }
            }
        }
    }
}