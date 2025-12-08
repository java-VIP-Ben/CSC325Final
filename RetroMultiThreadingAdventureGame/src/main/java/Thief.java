public class Thief extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("The Thief sneaks into a nearby town...");
            Thread.sleep(1500);
            System.out.println("The Thief returns with mysterious loot!");
        } catch (InterruptedException e) {
            System.err.println("Thief was interrupted.");
        }
    }
}

