package Collections;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("apple");
        fruits.add("banana");
        fruits.add("orange");

        for(String fruit: fruits) {
            System.out.println(fruit);
        }

        System.out.println("Total fruits: "+fruits.size());
    }
    
}
