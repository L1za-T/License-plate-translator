import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        boolean exit = false;
        Scanner usinput = new Scanner(System.in);
        menu(exit, usinput);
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
                    body(usinput.nextLine());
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
        System.out.println(finalString(year(subs[0]),cntSearch.parseFile("./src/counties.csv", subs[1]),subs[2]));
        // Make sure to double-check your logic. It took me far too long to notice that I wrote subs[2] and subs[3] instead of 1 and 2.
    }

    public static String year(String input){
        String result = "This vehicle was registered in ";
        String year = input.substring(0,2);

        if(input.length() == 2||Integer.parseInt(year) > 26){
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
        String lastNum = serial.substring(4,5);
        switch (lastNum){
            case "1":
                lastNum = "st";
                break;
            case "2":
                lastNum = "nd";
                break;
            case "3":
                lastNum = "rd";
                break;
            default:
                lastNum = "th";
                break;
        }
        return year + " in county " + county + ". It was the " + serial + lastNum + " registered in the county in that year.";
    }
}