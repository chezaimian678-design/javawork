import java.util.Objects;
public class Point implements Comparable<Point> {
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

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point)) return false;
        Point p = (Point) obj;
        return Double.compare(x, p.x) == 0&& Double.compare(y, p.y) == 0;

    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public int compareTo(Point other) {
        double d1 = x * x + y * y;
        double d2 = other.x * other.x + other.y * other.y;
        return Double.compare(d1, d2);
    }
}
