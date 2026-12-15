import java.io.Serializable;
import java.util.List;

public class Cluster implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Point centroid;
    private final List<Point> members;

    public Cluster(Point centroid, List<Point> members) {
        this.centroid = centroid;
        this.members = members;
    }

    public Point getCentroid() { return centroid; }
    public List<Point> getMembers() { return members; }
}
