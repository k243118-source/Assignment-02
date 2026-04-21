package Assignment02;

import java.util.ArrayList;

class DataStore<T> {

    private final ArrayList<T> data = new ArrayList<>();

    public void add(T item) {
        data.add(item);
    }

    public T get(int index) {
        return data.get(index);
    }

    public void swap(int i, int j) {
        T temp = data.get(i);
        data.set(i, data.get(j));
        data.set(j, temp);
    }
}
