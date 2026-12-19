import java.util.*;
import java.util.concurrent.*;

public class DistanceBenchmark {
    private static final int SIZE = 100_000;
    private static final int THREADS = 4;

    public static double calculate(Point[] points, int start, int step) {
        double sum = 0;
        for (int i = start; i < points.length; i += step)
        {
            for (int j = i + 1; j < points.length; j++)
            {
                double dx = points[i].getX() - points[j].getX();
                double dy = points[i].getY() - points[j].getY();
                sum += Math.sqrt(dx * dx + dy * dy);
            }
        }
        return sum;
    }
    public static void main(String[] args) throws Exception
    {
        Point[] points = new Point[SIZE];
        Random random = new Random(1234);
        for (int i = 0; i < SIZE; i++)
        {
            points[i] = new Point(i, random.nextDouble() * 100, random.nextDouble() * 100);
        }
        long start = System.nanoTime();
        double sum1 = calculate(points, 0, 1);
        double t1 = (System.nanoTime() - start) / 1000000.0;
        ExecutorService pool = Executors.newFixedThreadPool(THREADS);
        List<Future<Double>> futures = new ArrayList<>();
        double sum4 = 0;
        start = System.nanoTime();
        try
        {
            for (int i = 0; i < THREADS; i++)
            {
                int index = i;
                futures.add(pool.submit(() -> calculate(points, index, THREADS)));
            }
            for (Future<Double> f : futures)
            {
                sum4 += f.get();
            }
        }
        finally
        {
            pool.shutdown();
        }
        double t4 = (System.nanoTime() - start) / 1000000.0;
        System.out.println("单线程耗时：" + t1 + " ms");
        System.out.println("四线程耗时：" + t4 + " ms");
        System.out.println("加速比：" + t1 / t4);
        System.out.println("结果是否一致：" + (Math.abs(sum1 - sum4) < sum1 * 1e-8));
    }
}
