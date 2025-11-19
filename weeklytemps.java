import java.util.Scanner;

public class weeklytemps {

    //declare all the arrays I used
    static double[] highTempsTest = {72, 75, 78, 70, 77, 73, 70};
    static double[] lowTempsTest  = {55, 58, 60, 20, 59, 57, 54};

    static String[] weekdays = {"sunday", "monday", "tuesday", "wednesday",
            "thursday", "friday", "saturday"};

    static double[] highTempsC = new double[7];
    static double[] lowTempsC  = new double[7];


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String runAgain = "yes";

        System.out.println("Would you like to 1: use test temperatures, or 2: input custom week?");
        String response = input.nextLine();

        //test temperatures branch
        if(response.equals("1")) {
            while(runAgain.equals("yes")) {

                System.out.println("What would you like to see? (? for commands, X to quit): ");
                response = input.nextLine();
                response = response.toLowerCase();

                if(response.equals("?")) {
                    commands();
                }

                if(response.equals("x")) {
                    runAgain = "no";
                }

                if(response.equals("all temps")) {
                    printTempsTest();
                }
                if(response.equals("day temps")) {
                    dayTempsTest();
                }
                if(response.equals("warnings")) {
                    SDT();

                }
            }



        }

        //custom temperatures branch
        else{
            System.out.println("Enter high temperatures for the week: ");
            for(int i = 0; i <highTempsC.length; i++) {
                System.out.print(weekdays[i] + ": ");
                highTempsC[i] = input.nextDouble();
                System.out.println("");
            }
            System.out.println("Enter low temperatures for the week: ");
            for(int i = 0; i <lowTempsC.length; i++) {
                System.out.print(weekdays[i] + ": ");
                lowTempsC[i] = input.nextDouble();
                System.out.println("");
            }
            while(runAgain.equals("yes")) {
                System.out.println("What would you like to see? (? for commands, X to quit): ");
                response = input.nextLine();
                response = response.toLowerCase();

                if (response.equals("?")) {
                    commands();
                }

                if (response.equals("x")) {
                    runAgain = "no";
                }

                if (response.equals("all temps")) {
                    printTempsC();
                }

                if(response.equals("day temps")) {
                    dayTempsC();
                }
                if(response.equals("warnings")) {
                    SDC();
                }
            }
        }
    }

    //method to print all the different commands you can use
    public static void commands(){
        System.out.println("all temps - Lists all highs and lows for the week");
        System.out.println("day temps - Lists highs and lows for a specific day");
        System.out.println("warnings - Lists any days with unusually high or low temps");
    }

    //method to print the weekly temperatures for the test temperatures
    public static void printTempsTest(){
        System.out.println("        S    M    T    W    T    F    S");
        System.out.print("Highs: ");
        for(int i = 0 ; i < highTempsTest.length; i++) {
            System.out.print(highTempsTest[i] + " ");
        }
        System.out.println("");
        System.out.print("Lows:  ");
        for(int i  = 0 ; i < lowTempsTest.length; i++) {
            System.out.print(lowTempsTest[i] + " ");
        }
        System.out.println("");
        System.out.println("");
    }

    //method to print weekly temperatures for custom week
    public static void printTempsC(){
        System.out.println("        S    M    T    W    T    F    S");
        System.out.print("Highs: ");
        for(int i = 0 ; i < highTempsC.length; i++) {
            System.out.print(highTempsC[i] + " ");
        }
        System.out.println("");
        System.out.print("Lows:  ");
        for(int i  = 0 ; i < lowTempsC.length; i++) {
            System.out.print(lowTempsC[i] + " ");
        }
        System.out.println("");
        System.out.println("");
    }

    //method to get the temperature for a certain day in the test group
    public static void dayTempsTest(){
        Scanner input = new Scanner(System.in);
        int a = 0;

        System.out.print("Which day would you like to see the temperatures for?: ");
        String day = input.nextLine();
        day = day.toLowerCase();

        for(int i = 0 ; i < weekdays.length; i++) {
            if(weekdays[i].equals(day)) {
                System.out.println("The high on " + weekdays[i] + " is " + highTempsTest[i] + " and the low on " + weekdays[i] + " is " + lowTempsTest[i]);
                a = 2;
                break;
            }
        }
        if(a != 2){
            System.out.println("Invalid day, please try again.");
        }
    }

    //method to get the temperature for a certain day for a custom week
    public static void dayTempsC(){
        Scanner input = new Scanner(System.in);
        int a = 0;

        System.out.print("Which day would you like to see the temperatures for?: ");
        String day = input.nextLine();
        day = day.toLowerCase();

        for(int i = 0 ; i < weekdays.length; i++) {
            if(weekdays[i].equals(day)) {
                System.out.println("The high on " + weekdays[i] + " is " + highTempsC[i] + " and the low on " + weekdays[i] + " is " + lowTempsC[i]);
                a = 2;
                break;
            }
        }
        if(a != 2){
            System.out.println("Invalid day, please try again.");
        }
    }

    //method to average array numbers for SD
    public static double average(double[] temps){
        double sum = 0;
        for (int i = 0 ; i < temps.length ; i++){
            sum = sum + temps[i];
        }
        double average =  sum/temps.length;
        return average;
    }

    //standard deviation calculations for the warnings command for test array
    public static void SDT(){
        double avgHigh = average(highTempsTest);
        double avgLow = average(lowTempsTest);
        double sumDiff1 = 0;
        double sumDiff2 = 0;

        for(int i = 0 ; i < highTempsTest.length ; i++) {
            sumDiff1 = sumDiff1 + (Math.pow((highTempsTest[i] - avgHigh), 2));
        }
        for(int i = 0 ; i < lowTempsTest.length ; i++) {
            sumDiff2 = sumDiff2 + (Math.pow((lowTempsTest[i] - avgLow), 2));
        }

        double SD = Math.sqrt((sumDiff1 / 6));
        double SD2 = Math.sqrt((sumDiff2 / 6));

        double minTemp = avgLow - (2*SD2);
        double maxTemp = avgHigh + (2*SD);

        int x = 0;
        int y = 0;

        for(int i = 0; i < highTempsTest.length; i++){
            if(maxTemp < highTempsTest[i]){
                y = 1;
                break;
            }
        }
        for(int i = 0; i < lowTempsTest.length; i++){
            if(minTemp > lowTempsTest[i]){
                y = 1;
                break;
            }
        }


        if(x == 1) {
            System.out.println("Watch out! It gets hotter on the following day(s): ");
            for (int i = 0; i < highTempsTest.length; i++) {
                if (maxTemp < highTempsTest[i]) {
                    System.out.println(weekdays[i]);
                }
            }
        }
        if(y == 1) {
            System.out.println("Watch out! It gets colder on the following day(s): ");
            for (int i = 0; i < lowTempsTest.length; i++) {
                if (minTemp > lowTempsTest[i]) {
                    System.out.println(weekdays[i]);
                }
            }
        }
        else{
            System.out.println("No unusual temperatures this week.");
        }
    }

    //another SD calculation for the custom week
    public static void SDC(){
        double avgHigh = average(highTempsC);
        double avgLow = average(lowTempsC);
        double sumDiff1 = 0;
        double sumDiff2 = 0;

        for(int i = 0 ; i < highTempsC.length ; i++) {
            sumDiff1 = sumDiff1 + (Math.pow((highTempsC[i] - avgHigh), 2));
        }
        for(int i = 0 ; i < lowTempsC.length ; i++) {
            sumDiff2 = sumDiff2 + (Math.pow((lowTempsC[i] - avgLow), 2));
        }

        double SD = Math.sqrt((sumDiff1 / 6));
        double SD2 = Math.sqrt((sumDiff2 / 6));

        double minTemp = avgLow - (2*SD2);
        double maxTemp = avgHigh + (2*SD);

        int x = 0;
        int y = 0;

        for(int i = 0; i < highTempsC.length; i++){
            if(maxTemp < highTempsC[i]){
                y = 1;
                break;
            }
        }
        for(int i = 0; i < lowTempsC.length; i++){
            if(minTemp > lowTempsC[i]){
                y = 1;
                break;
            }
        }


        if(x == 1) {
            System.out.println("Watch out! It gets hotter on the following day(s): ");
            for (int i = 0; i < highTempsC.length; i++) {
                if (maxTemp < highTempsC[i]) {
                    System.out.println(weekdays[i]);
                }
            }
        }
        if(y == 1) {
            System.out.println("Watch out! It gets colder on the following day(s): ");
            for (int i = 0; i < lowTempsC.length; i++) {
                if (minTemp > lowTempsC[i]) {
                    System.out.println(weekdays[i]);
                }
            }
        }
        else{
            System.out.println("No unusual temperatures this week.");
        }
    }
}