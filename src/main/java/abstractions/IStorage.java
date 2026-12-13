package abstractions;

import java.util.List;
import java.util.UUID;

public interface IStorage<T> {
    boolean add(T object);
    boolean delete(UUID id);
    T getById(UUID id);
    List<T> getAll();
    T update(UUID id, T object);
}
