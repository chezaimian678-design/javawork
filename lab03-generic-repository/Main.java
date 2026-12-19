import java.io.IOException;
import java.util.*;
public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
            GenericRepository<Point> points = new GenericRepository<>();
            points.add(new Point(1, 3.0, 4.0));
            points.add(new Point(2, 5.0, 6.0));
            points.save("points.dat");
            points.load("points.dat");
            System.out.println("点的数量：" + points.getAll().size());
            GenericRepository<StudentRecord> students = new GenericRepository<>();
            students.add(new StudentRecord(1, "张三"));
            students.add(new StudentRecord(2, "李四"));
            students.save("students.dat");
            students.load("students.dat");
            System.out.println("学生数量：" + students.getAll().size());
            List<Point> members = new ArrayList<>();
            for (int i = 1; i <= 500; i++)
            {
                members.add(new Point(i, i, i));
            }
            Point center = new Point(-1, 250.5, 250.5);
            Cluster cluster = new Cluster(center, members);
            List<Cluster> clusters = new ArrayList<>();
            clusters.add(cluster);
            ClusterModel model = new ClusterModel(clusters);
            GenericRepository<ClusterModel> repository =new GenericRepository<>();
            repository.add(model);
            repository.save("model.dat");
            System.out.println("模型保存成功");
    }
}
