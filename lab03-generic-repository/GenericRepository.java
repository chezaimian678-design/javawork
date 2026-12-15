import java.io.*;
import java.util.*;

public class GenericRepository<T extends Serializable> implements Repository<T> {
    private List<T> memoryStore = new ArrayList<>();

    @Override
    public void add(T entity) {
        if (entity != null) 
        {
            memoryStore.add(entity);
        }
    }

    @Override
    public List<T> getAll() {
        return Collections.unmodifiableList(memoryStore);
    }

    public void update(int index, T entity) {
        memoryStore.set(index, entity);
    }

    public void remove(int index) {
        memoryStore.remove(index);
    }
    public void addAllFrom(List<? extends T> source) {
        for (T item : source)
        {
            add(item);
        }
    }

    public void exportTo(List<? super T> target) {
        target.addAll(memoryStore);
    }

    @Override
    public void save(String filePath) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(filePath)))) {
            out.writeObject(memoryStore);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void load(String filePath) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(filePath)))) {
            memoryStore = (List<T>) in.readObject();
        }
    }
}
