public class Princess extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("The Princess thinks about joining your campaign...");
            Thread.sleep(2500);
            System.out.println("The Princess happily agrees and joins your adventure!");
        } catch (InterruptedException e) {
            System.err.println("Princess was interrupted.");
        }
    }
}

