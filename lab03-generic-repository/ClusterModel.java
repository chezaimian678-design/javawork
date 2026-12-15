import java.io.Serializable;
import java.util.List;

public class ClusterModel implements Serializable {
    private static final long serialVersionUID = 1L;
    private final List<Cluster> clusters;

    public ClusterModel(List<Cluster> clusters) {
        this.clusters = clusters;
    }

    public List<Cluster> getClusters() { return clusters; }
}
