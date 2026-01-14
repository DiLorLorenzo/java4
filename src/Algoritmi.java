import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class Algoritmi {


    public static List<Product> esercizio1(List<Product> products) {
        return products.stream()
                .filter(p -> "Books".equalsIgnoreCase(p.getCategory()))
                .filter(p -> p.getPrice() != null && p.getPrice() > 100)
                .toList();
    }


    public static List<Order> esercizio2(List<Order> orders) {
        return orders.stream()
                .filter(o -> o.getProducts().stream()
                        .anyMatch(p -> "Baby".equalsIgnoreCase(p.getCategory())))
                .toList();
    }


    public static List<Product> esercizio3(List<Product> products) {
        return products.stream()
                .filter(p -> "Boys".equalsIgnoreCase(p.getCategory()))
                .map(p -> new Product(
                        p.getId(),
                        p.getName(),
                        p.getCategory(),
                        p.getPrice() * 0.90
                ))
                .toList();
    }



}
