import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        boolean exit = false;
        int yearCutOff = 50; //set this to the upper before which a car can be made in the 2000's instead of 1900's.
        Scanner usInput = new Scanner(System.in);
        menu(exit, usInput, yearCutOff);
    }

    public static void menu(boolean exit, Scanner usinput, int currentYear) throws FileNotFoundException {
        System.out.println("Please select an option.");
        System.out.println("1 - Check License Plate.");
        System.out.println("2 - Exit.");
        int choice = Integer.parseInt(usinput.nextLine());

        while(!exit){
            switch (choice){
                case 1:
                    System.out.println("Please enter a license plate number:");
                    body(usinput.nextLine(), currentYear);
                    System.out.println("---------------------------------------");
                    System.out.println("Would you like to check another number?");
                    System.out.println("1- Yes.");
                    System.out.println("2- No. This will exit the program.");
                    choice = Integer.parseInt(usinput.nextLine());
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
    public static void body(String input, int currentYear) throws FileNotFoundException {
        //Splits the input string and sends each part to its required method.
        String[] subs = input.split("-");
        FileSearch cntSearch = new FileSearch();
        System.out.println(finalString(year(subs[0],currentYear),cntSearch.parseFile("./src/counties.csv", subs[1]),subs[2]));
        // Make sure to double-check your logic. It took me far too long to notice that I wrote subs[2] and subs[3] instead of 1 and 2.
    }

    public static String year(String input, int currentYear){
        String result = "This vehicle was registered in ";
        String prefix = "20";

        //This checks the first two numbers to see if the full year should be a 19 or a 20.
        switch(input.length()){
            case 2:
                if(Integer.parseInt(input) > currentYear){
                    prefix = "19";
                }
                result = result + prefix + input;
            break;

            case 3:
                //This checks whether the vehicle was registered after 2013, because only vehicles registered in or after that year have half year codes.
                if(Integer.parseInt(input.substring(0, 2)) <13 ){
                    result = result + prefix + input.substring(0,2);
                } else{
                    switch (input.charAt(2)){
                        case '1':
                            result = result + "the first half of " + prefix + input.substring(0, 2);
                        break;
                        case '2':
                            result = result + "the second half of " + prefix + input.substring(0, 2);
                        break;
                        default:
                            result = "Error: Invalid year half code.";
                        break;
                    }
                }
//
//                if(input.charAt(2) != '1' || input.charAt(2) != '2'){
//                    if (input.charAt(2) == '1') {
//                        result = result + "the first half of " + prefix + input.substring(0, 2);
//                    } else if (input.charAt(2) == '2') {
//                        result = result + "the second half of " + prefix + input.substring(0, 2);
//                    } else {
//                        result = "Error: Invalid year half code.";
//                    }
//                }

            break;

            default:
                result = "Error: Invalid year entry length. Please try again.";
                break;
        }
//        if(input.length() == 2 && Integer.parseInt(year) > currentYear){
//            result = result + "19" + year;
//        }
//        else{
//            //This handles the new year-end codes, 1 and two for the first and second half of a year.
//            if(input.charAt(2) != '-'){
//                if (input.charAt(2) == '1'){
//                    result = result + "the first half of 20" + year;
//                }
//                else{
//                    result = result + "the second half of 20" + year;
//                }
//            }
//            else {
//                result = result + "20" + year;
//            }
//        }
        return result;
    }

    public static String finalString(String year, String county, String serial){
        String lastNum = serial.substring(3,5);
            if(lastNum.charAt(0) == '1'){
                lastNum = "th";
            }else {
                switch (lastNum.charAt(1)){
                    case '1':
                        lastNum = "st";
                        break;
                    case '2':
                        lastNum = "nd";
                        break;
                    case '3':
                        lastNum = "rd";
                        break;
                    default:
                        lastNum = "th";
                        break;
                }
            }
        // Deals with the number suffixes. The if statement checks whether the serial number would be a -teenth or not. The switch statements handles everything else.

        return year + ", in county " + county + ". It was the " + serial.substring(0,2) + "," + serial.substring(2,5) + lastNum + " registered in the county in that year.";
        // Puts together coherent sentences, inserting the correct details instead of printing to separate lines.
    }
}