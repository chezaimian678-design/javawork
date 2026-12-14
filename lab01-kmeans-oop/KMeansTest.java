public class KMeansTest
{
    public static void main(String[] args)
    {
        Point p1 = new Point(1, 0, 0);
        Point p2 = new Point(2, 3, 4);
        DistanceMetric d1 = new EuclideanDistance();
        DistanceMetric d2 = new ManhattanDistance();
        System.out.println(d1.calculate(p1, p2));
        System.out.println(d2.calculate(p1, p2));
        Cluster c = new Cluster(p1);
        c.updateCentroid();
        System.out.println(c.getCentroid());
    }
}