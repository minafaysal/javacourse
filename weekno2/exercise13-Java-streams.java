import java.util.*;
import java.util.stream.Collectors;

public class Exercise {
    public static void main(String[] args) {
        List<String> products = Arrays.asList(
                "Laptop", "Pen", "Notebook", "Headphones", "Smartphone"
        );

        List<String> filteredProducts = products.stream()
                .filter(product -> product.length() > 5)
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Original List: " + products);
        System.out.println("Filtered Products: " + filteredProducts);
    }
}