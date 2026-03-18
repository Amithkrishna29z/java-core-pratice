import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        try {
            File file=new File("notes.txt");
            Scanner scanner = new Scanner(file);

            while(scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

            scanner.close();
        } catch(Exception e) {
            System.out.println("File not found");
        }
    }
}
