import java.io.FileNotFoundException;
import java.io.File;
import java.util.Scanner;


public class FileSearch {

    public String parseFile(String fileName, String searchStr) throws FileNotFoundException {
        Scanner scan = new Scanner(new File(fileName));
        scan.useDelimiter(",");
        int i = 0;
        while(!scan.next().equalsIgnoreCase(searchStr)){
            i++;
        }
        for(int j = i; j < i+25; j++){
            scan.next();
        }
        return scan.next();
    }
}