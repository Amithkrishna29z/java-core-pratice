import java.util.Arrays;
import java.util.List;

public class Main {
public static void main(String[] args) {
    
    List<String> names= Arrays.asList("amith","john","arun");

    names.stream()
    .map(name->name.toUpperCase())
    .forEach(System.out::println);
}
    
}
