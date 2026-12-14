import java.io.*;
import java.util.*;

public class RobustDatasetCleaner {
    public static Point parseLine(int lineNum, String line) throws CorruptedDataException {
       String[] data = line.trim().split("\\s+");
       if (data.length != 2){ throw new CorruptedDataException(lineNum, "坐标格式错误");}
       try 
       {
        double x = Double.parseDouble(data[0]);
        double y = Double.parseDouble(data[1]);

       if (!Double.isFinite(x) || !Double.isFinite(y)|| Math.abs(x) > 1000 || Math.abs(y) > 1000)
       {throw new OutOfRangeException(lineNum, "坐标超出范围");}
       return new Point(lineNum, x, y);
        }
        catch (NumberFormatException e)
        {throw new CorruptedDataException(lineNum, "坐标不是数字");}
    }

    public static Set<Point> cleanAndLoad(String path) {
        Set<Point> validPoints = new HashSet<>();
        int lineNum = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) 
        {
        String line;
        while ((line = reader.readLine()) != null)
        {
            lineNum++;
            if (line.trim().isEmpty()) continue;
            try
            {
                Point p = parseLine(lineNum, line);
                validPoints.add(p);
            } 
            catch (CorruptedDataException e) 
            {
            System.err.println(e.getMessage());
            }
        }
    } 
    catch (IOException e)
    {
    System.err.println("文件读取失败：" + e.getMessage());
    }
        return validPoints;
    }

    public static Map<String, List<Point>> groupByQuadrant(Set<Point> points) {
        Map<String, List<Point>> groups = new HashMap<>();
        groups.put("Q1", new ArrayList<>());
        groups.put("Q2", new ArrayList<>());
        groups.put("Q3", new ArrayList<>());
        groups.put("Q4", new ArrayList<>());
        for (Point p : points)
        {
            double x = p.getX();
            double y = p.getY();
            if (x > 0 && y > 0)
                groups.get("Q1").add(p);
            else if (x < 0 && y > 0)
                groups.get("Q2").add(p);
            else if (x < 0 && y < 0)
                groups.get("Q3").add(p);
            else if (x > 0 && y < 0)
                groups.get("Q4").add(p);
        }
        for (List<Point> list : groups.values())
        {
            Collections.sort(list, new Comparator<Point>() 
            {
            public int compare(Point a, Point b)
            {
                return Double.compare(b.getX(), a.getX());
            }
            });
        }
        return groups;
    }
}

