import java.io.Serializable;

public class StudentRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int id;
    private final String name;

    public StudentRecord(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}
