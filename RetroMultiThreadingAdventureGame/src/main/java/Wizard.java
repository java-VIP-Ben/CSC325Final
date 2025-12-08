public class Wizard extends Thread {

    @Override
    public void run() {
        try {
            System.out.println("The Wizard begins chanting an ancient spell...");
            Thread.sleep(1800);
            System.out.println("The Wizard completes the magical quest!");
        } catch (InterruptedException e) {
            System.err.println("Wizard was interrupted.");
        }
    }
}

