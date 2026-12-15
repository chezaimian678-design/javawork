import java.io.Serializable;

public class Point implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int id;
    private final double x;
    private final double y;

    public Point(int id, double x, double y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public int getId() { return id; }
    public double getX() { return x; }
    public double getY() { return y; }
}
