class TicketBooking {
    int seats = 1;
    synchronized void book(String name) {
        if (seats > 0) {
            System.out.println(name + " booked the seat");
            seats--;
        } else {
            System.out.println(name + " failed to book");
        }
    }

    public static void main(String[] args) {
        TicketBooking t = new TicketBooking();
        Thread t1 = new Thread(() -> t.book("Yusuf Khan"));
        Thread t2 = new Thread(() -> t.book("Parth Gupta"));
        t1.start();
        t2.start();
    }
}
