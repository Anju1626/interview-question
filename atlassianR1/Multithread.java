public class Multithread implements Runnable {
    int id;
    volatile int variable = 0;

    Multithread(int id) {
        this.id = id;
    }

    @Override
    public synchronized void run() {
        variable++;
        System.out.println("running thread");
    }
}
