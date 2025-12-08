public class Son extends Thread {

    public boolean finished = false;

    @Override
    public void run() {
        try {
            System.out.println("The Son prepares for the race...");
            Thread.sleep(1500); // son's speed
            System.out.println("The Son finishes the race!");
        } catch (InterruptedException e) {
            System.err.println("Son was interrupted.");
        }

        finished = true;
    }
}

