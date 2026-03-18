import java.util.Arrays;
import java.util.List;

public class Main {
public static void main(String[] args) {
    
    List<Integer> numbers= Arrays.asList(9,4,2,7,5);

    numbers.stream()
    .sorted()
    .forEach(System.out::println);
}
    
}
