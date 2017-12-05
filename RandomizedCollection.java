import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ThreadLocalRandom;

public final class RandomizedCollection {
    private final ArrayList<Integer> values = new ArrayList<>();
    private final Map<Integer, LinkedHashSet<Integer>> positions = new HashMap<>();

    public boolean insert(int value) {
        LinkedHashSet<Integer> indices = positions.computeIfAbsent(value, key -> new LinkedHashSet<>());
        boolean first = indices.isEmpty();
        indices.add(values.size());
        values.add(value);
        return first;
    }

    public boolean remove(int value) {
        LinkedHashSet<Integer> indices = positions.get(value);
        if (indices == null) return false;
        int hole = indices.iterator().next();
        indices.remove(hole);

        int last = values.size() - 1;
        if (hole != last) {
            int moved = values.get(last);
            values.set(hole, moved);
            LinkedHashSet<Integer> movedIndices = positions.get(moved);
            movedIndices.remove(last);
            movedIndices.add(hole);
        }
        values.remove(last);
        if (indices.isEmpty()) positions.remove(value);
        return true;
    }

    public int getRandom() {
        if (values.isEmpty()) throw new NoSuchElementException("Collection is empty");
        return values.get(ThreadLocalRandom.current().nextInt(values.size()));
    }

    public static void main(String[] args) {
        RandomizedCollection collection = new RandomizedCollection();
        System.out.println(collection.insert(5));
        System.out.println(collection.insert(5));
        System.out.println(collection.remove(5));
        System.out.println(collection.getRandom());
    }
}
