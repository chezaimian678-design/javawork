import java.util.ArrayList;
import java.util.List;

public class Cluster {
    private Point centroid;
    private final List<Point> members = new ArrayList<>();

    public Cluster(Point initialCentroid) {
        centroid = initialCentroid;
    }

    public void addPoint(Point p) { members.add(p); }
    public void clear() { members.clear(); }
    public Point getCentroid() { return centroid; }
    public List<Point> getMembers() { return members; }

    public void updateCentroid() {
        if (members.isEmpty()) return;
        double sumX = 0;
        double sumY = 0;
        for (Point p : members)
        {
            sumX += p.getX();
            sumY += p.getY();
        }
        centroid = new Point(-1, sumX / members.size(),sumY / members.size());
    
    }
}
