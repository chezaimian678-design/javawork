import java.io.*;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.*;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final ExecutorService computePool;

    public ClientHandler(Socket socket, ExecutorService computePool) {
        this.socket = socket;
        this.computePool = computePool;
    }

    @Override
    public void run() {
        try (Socket s = socket;BufferedReader reader = new BufferedReader(new InputStreamReader(s.getInputStream()));PrintWriter writer = new PrintWriter(s.getOutputStream(), true))
        {
            s.setSoTimeout(30000);
            writer.println("CONNECT_ACK");
            List<Point> points = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null)
            {
                if (line.equalsIgnoreCase("END"))
                {
                    break;
                }
                String[] data = line.trim().split("\\s+");
                if (data.length == 2)
                {
                    double x = Double.parseDouble(data[0]);
                    double y = Double.parseDouble(data[1]);
                    points.add(new Point(-1, x, y));
                }
            }
            long start = System.currentTimeMillis();
            Point center = parallelComputeCentroid(points);
            long time = System.currentTimeMillis() - start;
            writer.println("RESULT: " + points.size() + " " + center.getX() + " " + center.getY() + " " + time + "ms");
        }
        catch (Exception e)
        {
            System.out.println("处理异常：" + e.getMessage());
        }
    }

    private Point parallelComputeCentroid(List<Point> points)
            throws InterruptedException, ExecutionException {
        if (points.isEmpty())
        {
            throw new IllegalArgumentException("点集不能为空");
        }
        int size = points.size();
        int step = (size + 3) / 4;
        List<Future<double[]>> futures = new ArrayList<>();
        for (int i = 0; i < size; i += step)
        {
            int end = Math.min(i + step, size);
            List<Point> slice = points.subList(i, end);
            PartialCentroidTask task = new PartialCentroidTask(slice);
            futures.add(computePool.submit(task));
        }
        double sumX = 0;
        double sumY = 0;
        int count = 0;

        for (Future<double[]> future : futures)
        {
            double[] result = future.get();
            sumX += result[0];
            sumY += result[1];
            count += (int) result[2];
        }
        return new Point(-1, sumX / count, sumY / count);
    }
}
