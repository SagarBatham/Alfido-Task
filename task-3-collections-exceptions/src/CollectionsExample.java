import java.util.*;

public class CollectionsExample {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("apple");
        list.add("banana");

        Set<String> set = new HashSet<>(list);

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "one");

        System.out.println("List: " + list);
        System.out.println("Set: " + set);
        System.out.println("Map: " + map);

        try {
            checkValue(null);
        } catch (InvalidDataException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
    }

    static void checkValue(String s) throws InvalidDataException {
        if (s == null) throw new InvalidDataException("Value must not be null");
    }
}
