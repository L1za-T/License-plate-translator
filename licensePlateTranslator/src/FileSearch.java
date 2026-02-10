import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;


public class FileSearch {

    public String parseFile(String fileName, String searchStr) throws FileNotFoundException {
        Scanner scan = new Scanner(new File(fileName));
        scan.useDelimiter(",");
        int i = 0;
        // This part finds the entered prefix and counts how many items it went through to find it.
        while(!scan.next().equalsIgnoreCase(searchStr)){
            i++;
        }
        // Indexing system. There's 26 county prefixes, each corresponding to a county name. We read from a list until we find the prefix entered.
        // Then add 25 to it, which should take us to the corresponding county name for each prefix.
        // Prefix 3, CW + 25 = position 28, which is Carlow. Keep in mind we're counting from 0.
        for(int j = i; j < i+25; j++){
            scan.next();
        }
        return scan.next();
    }
}