import java.util.Random;

public class Pi {
    public static void main(String[] args) {
        final long N = 1_000_000L;
        Random rand = new Random();

        long inCircle = 0;
        long start = System.nanoTime();

        for (long i = 0; i < N; i++) {
            double x = rand.nextDouble();
            double y = rand.nextDouble();
            if (x*x + y*y <= 1.0) {
                inCircle++;
            }
        }

        double pi = 4.0 * (double)inCircle / N;
        long end = System.nanoTime();

        double time = (end - start) / N;

        System.out.println("PI: " + pi);
        System.out.println("TIME: " + time + "ms");
    }
}