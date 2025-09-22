import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PiThreads {
    static class Thr extends Thread {
        private final long points;
        private long inCircle = 0;

        Thr(long points) {
            this.points = points;
        }

        @Override
        public void run() {
            Random rand = new Random();
            long count = 0;
            for (long i = 0; i < points; i++) {
                double x = rand.nextDouble();
                double y = rand.nextDouble();
                if (x*x + y*y <= 1.0) {
                    count++;
                }
            }
            inCircle = count;
        }

        public long getPoints() {
            return inCircle;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final long N = 1_000_000;
        int [] threadCounts = {2, 4, 8, 16, 32, 64};

        for (int threads : threadCounts) {
            long start = System.nanoTime();

            long pointsPerThread = N / threads;
            Thr[] thr = new Thr[threads];

            for (int i = 0; i < threads; i++) {
                thr[i] = new Thr(pointsPerThread);
                thr[i].start();
            }

            long inCircleTotal = 0;
            for (Thr t : thr) {
                t.join();
                inCircleTotal += t.getPoints();
            }

            double pi = 4.0 * inCircleTotal / N;

            long end = System.nanoTime();
            long time = (end - start) / N;

            System.out.printf("Потоків: %2d | pi = %.10f | Час: %d ms%n", threads, pi, time);
        }


    }
}
