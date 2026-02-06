import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        boolean exit = false;
        Scanner usinput = new Scanner(System.in);
//        FileSearch cntSearch = new FileSearch();

//        String testCase = "131-W-12345";
//        splitter(testCase);
//        System.out.println(year(testCase));
        menu(exit, usinput);
//        System.out.println(cntSearch.parseFile("src/counties.csv", "WX"));
    }

    public static void menu(boolean exit, Scanner usinput) throws FileNotFoundException {
        System.out.println("Please select an option.");
        System.out.println("1 - Check License Plate.");
        System.out.println("2 - Exit.");
        int choice = Integer.parseInt(usinput.nextLine());

        while(!exit){
            switch (choice){
                case 1:
                    System.out.println("Please enter a license plate number.");
//                    body(usinput.nextLine());
                    body("131-W-12345");
                    exit = true;
                    break;

                case 2:
                    exit = true;
                    break;
            }
        }
    }
/*
    public static String year(String input){
        String result = "This vehicle was registered in ";

        if(Integer.parseInt(input.substring(0,2)) > 26){
            result = result + "19" + input.substring(0,2);
        }
        else{
            result = result + "20" + input.substring(0,2);
        }

        return result;
    }
 */
    public static void body(String input) throws FileNotFoundException {
        String[] subs = input.split("-");
        FileSearch cntSearch = new FileSearch();
        System.out.println(subs[0]);
        System.out.println(subs[1]);
        System.out.println(subs[2]);
        System.out.println(finalString(year(subs[0]),(cntSearch.parseFile("./src/counties.csv", subs[2])),subs[3]));
    }

    public static String year(String input){
        String result = "This vehicle was purchased in ";
        String year = input.substring(0,1);

        if(input.length() == 2||Integer.parseInt(input) > 26){
            result = result + "19" + year;
        }
        else{
            if(input.charAt(2) != '-'){
                if (input.charAt(2) == '1'){
                    result = result + "the first half of 20" + year;
                }
                else{
                    result = result + "the second half of 20" + year;
                }
            }
            else {
                result = result + "20" + year;
            }
        }
        return result;
    }

    public static String finalString(String year, String county, String serial){
//        return year + "in county " + county + serial;
        return year;
    }
}