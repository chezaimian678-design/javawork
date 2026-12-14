import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Point> points = new ArrayList<>();
        try (Scanner input = new Scanner(new File("input_points.txt")))
        {
            while (input.hasNext())
            {
                double x = input.nextDouble();
                double y = input.nextDouble();
                points.add(new Point(points.size() + 1, x, y));
            }
        }
        KMeans model = new KMeans(2, new EuclideanDistance());
        List<Cluster> result = model.fit(points, 100, 0.000001);
        try (PrintWriter out = new PrintWriter("result.txt"))
        {
            for (int i = 0; i < result.size(); i++)
            {
                Cluster c = result.get(i);
                System.out.println("Cluster " + i);
                System.out.println(c.getCentroid());
                System.out.println(c.getMembers());
                out.println("Cluster " + i);
                out.println(c.getCentroid());
                out.println(c.getMembers());
   
            }
        }
    }
}
