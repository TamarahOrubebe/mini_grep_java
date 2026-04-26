import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;

public class Minigrep {
    public static ArrayList<String> search(String searchString, File path) {
        String text;
        ArrayList<String> list = new ArrayList<>(); 
        try (Scanner input = new Scanner(path)) {

           
            while(input.hasNextLine()) {
                text = input.nextLine();
                if(text.contains(searchString)) {
                    list.add(text);
                }
            }
         } catch(IOException e) {
             System.err.println("Error: " + e.getMessage());
         }
         return list; 
    }


    public static ArrayList<String> searchIgnoreCase(String searchString, File path) {
        String text;
        ArrayList<String> list = new ArrayList<>(); 
        try (Scanner input = new Scanner(path)) {

           
            while(input.hasNextLine()) {
                text = input.nextLine();
                if(text.toLowerCase().contains(searchString.toLowerCase())) {
                    list.add(text);
                }
            }
         } catch(IOException e) {
             System.err.println("Error: " + e.getMessage());
         }
        return list;
    }
}
