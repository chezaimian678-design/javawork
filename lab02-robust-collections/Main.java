import java.util.*;
public class Main {
    public static void main(String[] args) {
        String path = "corrupted_points.txt";
        Set<Point> points = RobustDatasetCleaner.cleanAndLoad(path);
        System.out.println("有效点数量：" + points.size());
        List<Point> list = new ArrayList<>(points);
        Collections.sort(list);
        System.out.println("按距离升序：" + list);

        Map<String, List<Point>> groups =
            RobustDatasetCleaner.groupByQuadrant(points);
        for (int i = 1; i <= 4; i++)
        {
            System.out.println("Q" + i + "：" + groups.get("Q" + i));
        }
    }
}
