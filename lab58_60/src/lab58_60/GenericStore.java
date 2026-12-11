package lab58_60;

import java.util.ArrayList;
import java.util.List;

public class GenericStore<T> {
    private final List<T> records = new ArrayList<>();

    public void add(T item) {
        records.add(item);
    }

    public List<T> getAll() {
        return records;
    }
}