import java.util.List;
import java.util.concurrent.Callable;

public class PartialCentroidTask implements Callable<double[]> {
    private final List<Point> slice;

    public PartialCentroidTask(List<Point> slice) {
        this.slice = slice;
    }

    @Override
    public double[] call() {
        double sumX = 0;
        double sumY = 0;
        for (Point p : slice)
    {
        sumX += p.getX();
        sumY += p.getY();
    }
        return new double[]{sumX, sumY, slice.size()};
    }
}
