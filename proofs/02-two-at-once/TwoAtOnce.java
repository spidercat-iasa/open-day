// Proof for the risk: two families press the button at the same moment and one seat is left.
// Run:  java TwoAtOnce.java

public class TwoAtOnce {

    static final int MAX = 25;
    static final int ROUNDS = 1000;

    static int seatsTaken;

    // What the app does for one family: look, decide, write.
    // The pause stands for the time it takes to write to the database.
    static void takeSeat() throws InterruptedException {
        if (seatsTaken < MAX) {
            Thread.sleep(1);
            seatsTaken = seatsTaken + 1;
        }
    }

    // The same thing, but only one family at a time may be inside.
    static synchronized void takeSeatOneAtATime() throws InterruptedException {
        takeSeat();
    }

    static int countOverbooked(boolean oneAtATime) throws InterruptedException {
        int overbooked = 0;
        for (int i = 0; i < ROUNDS; i++) {
            seatsTaken = MAX - 1;                 // one seat is left
            Runnable family = () -> {
                try {
                    if (oneAtATime) {
                        takeSeatOneAtATime();
                    } else {
                        takeSeat();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            };
            Thread first = new Thread(family);
            Thread second = new Thread(family);
            first.start();
            second.start();
            first.join();
            second.join();
            if (seatsTaken > MAX) {
                overbooked++;
            }
        }
        return overbooked;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("One seat left, two families at once, " + ROUNDS + " times.");
        System.out.println("Both let in together:  the group went over its limit "
                + countOverbooked(false) + " times");
        System.out.println("One at a time:         the group went over its limit "
                + countOverbooked(true) + " times");
    }
}
