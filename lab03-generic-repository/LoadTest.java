import java.io.IOException;

public class LoadTest {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        GenericRepository<ClusterModel> repository = new GenericRepository<>();
        repository.load("model.dat");
        ClusterModel model = repository.getAll().get(0);
    Cluster cluster = model.getClusters().get(0);
    Point center = cluster.getCentroid();
    int count = cluster.getMembers().size();
    System.out.println("成员数量：" + count);
    System.out.println("中心坐标：" + center.getX() + ", " + center.getY());
    if (count == 500 && center.getX() == 250.5 && center.getY() == 250.5)
    {
        System.out.println("数据恢复成功");
    } 
    else
    {
        throw new AssertionError("数据恢复失败");
    }
    }
}
