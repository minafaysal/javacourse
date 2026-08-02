import java.util.*;

public class Exercise {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Alice", "David", "Bob");

        Set<String> uniqueNames = new LinkedHashSet<>(names);

        System.out.println("Original List: " + names);
        System.out.println("Unique Names: " + uniqueNames);
    }
}