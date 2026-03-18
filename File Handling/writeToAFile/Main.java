import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        
        try {

            FileWriter writer = new FileWriter("notes.txt");

            writer.write("Learning java file handling");
            writer.write("\nSpring Boot is awesome");

            writer.close();

            System.out.println("File written successfully");
        }catch(IOException e) {
            System.out.println("Error writing the file");
        }
    }
}
