import java.io.File;
import java.util.ArrayList;

public class MinigrepDriver {

    public static void main(String[] args) {
        if(args.length < 2) {
            System.err.println("Minigrep was entered without the correct number of arguments");
            return;
        }
        ArrayList<String> list;
        File userFile;

        if(args[0].equals("-i")) {           
            userFile = new File(args[2]);
            list = Minigrep.searchIgnoreCase(args[1], userFile);
        } else {
            userFile = new File(args[1]);
            list = Minigrep.search(args[0], userFile);
        }

       if (list.size() == 0) {
           System.out.println(" ");
        } else { 
           for(String s: list) {
               System.out.println(s);
           }
        }
    }

}
