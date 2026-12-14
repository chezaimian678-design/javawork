import java.util.List;
import java.util.ArrayList;
public class KMeans {
    private final int k;
    private final DistanceMetric metric;

    public KMeans(int k, DistanceMetric metric) {
        this.k = k;
        this.metric = metric;
    }

    public List<Cluster> fit(List<Point> points, int maxIter, double tol) {
        List<Cluster> clusters = new ArrayList<>();
        for (int i = 0; i < k; i++)
        {
            clusters.add(new Cluster(points.get(i)));
        }
        for (int iter = 0; iter < maxIter; iter++)
        {
            for (Cluster c : clusters)
            {
                c.clear();
            }
            for (Point p : points)
            {
                double minDistance = Double.MAX_VALUE;
                int nearest = 0;
                for (int i = 0; i < k; i++)
                {
                    double distance = metric.calculate(p, clusters.get(i).getCentroid());
                    if (distance < minDistance)
                    {
                    minDistance = distance;
                    nearest = i;
                    }
                }
                clusters.get(nearest).addPoint(p);
            }
            double maxMove = 0;
            for (Cluster c : clusters)
            {
                Point old = c.getCentroid();
                c.updateCentroid();
                double move = metric.calculate(old, c.getCentroid());
                if (move > maxMove) 
                {
                    maxMove = move;
                }
            }
            if (maxMove <= tol)
            {
                break;
            }
        }
        return clusters;
    }
}
