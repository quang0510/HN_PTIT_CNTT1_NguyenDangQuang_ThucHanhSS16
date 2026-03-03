package Session_16;

import java.util.List;

public interface IRespository<T> {
    boolean add(T item);
    boolean removeById(String id);
    T findById(String id);
    List<T> findAll();
}
