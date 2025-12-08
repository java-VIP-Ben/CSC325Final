public class Knight extends Thread {

    private int speed;
    public boolean finished = false;

    public Knight(int speed) {
        this.speed = speed;
    }

    @Override
    public void run() {
        try {
            System.out.println("The Knight begins his quest...");

            // Simple “speed” simulation—lower value = slower
            Thread.sleep(2000 / speed);

            System.out.println("The Knight has completed his quest!");
        } catch (InterruptedException e) {
            System.err.println("Knight was interrupted.");
        }

        finished = true;
    }
}

