package com.pluralsight;

import java.util.Scanner;

public class MainWithMethods {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Hello world!");

        //what are my known values?
        double priceOfBasicCarRentalPerDay = 29.99;
        float percentSurchargeForUnderage = 0.30f;
        int userAgeLimit = 25;
        
        //what values do I need to get from the user?
        String pickupDate = promptForString("When do you want to rent the car");
        int numberOfDays = promptForInt("How many days do you need it");
        boolean optionTollTag = promptForYesNo("Do you want a tool tag");
        boolean optionGPS = promptForYesNo("Do you want a GPS");
        boolean optionsRoadsideAssistance = promptForYesNo("Do you want Roadside Assistance");
        int age = promptForInt("How old are you");

        //what needs to be calculated?
        double basicCarRentalAmount = numberOfDays * priceOfBasicCarRentalPerDay ;
        double optionsAmount = calcOptionAmount(numberOfDays, optionTollTag, optionGPS, optionsRoadsideAssistance);
        double underageSurcharge = (age < userAgeLimit) ? basicCarRentalAmount * percentSurchargeForUnderage : 0;
        double totalCost = basicCarRentalAmount + optionsAmount + underageSurcharge;

        //display the results.
        System.out.println("Here is the quote for your rental:");
        System.out.printf("Basic Car Rental:    $%.2f\n",basicCarRentalAmount);
        System.out.printf("Options:             $%.2f\n",optionsAmount);
        System.out.printf("Underage Surcharge:  $%.2f\n",underageSurcharge);
        System.out.printf("Total:               $%.2f\n",totalCost);

    }

    private static double calcOptionAmount(int numberOfDays, boolean optionTollTag, boolean optionGPS, boolean optionsRoadsideAssistance ){
        double priceOfOptionTollTag = 3.95;
        double priceOfOptionGPS = 2.95;
        double priceOfOptionRoadsideAssistance = 3.95;

        double dayprice = (optionTollTag) ? priceOfOptionTollTag : 0;
        dayprice += (optionGPS) ? priceOfOptionGPS : 0;
        dayprice += (optionsRoadsideAssistance) ? priceOfOptionRoadsideAssistance : 0;

        return numberOfDays * dayprice;
    }

    private static boolean promptForYesNo(Scanner scanner, String questionToAsk){
        System.out.print(questionToAsk + "(Y/N): ");
        String result = scanner.nextLine();
        return (result.equalsIgnoreCase("Y") || result.equalsIgnoreCase("YES") || result.equalsIgnoreCase("yup"));
    }

    private static int promptForInt(String questionToAsk){
        System.out.print(questionToAsk + ": ");
        int result = scanner.nextInt();
        scanner.nextLine();
        return result;
    }

    private static String promptForString(String questionToAsk){
        System.out.print(questionToAsk + ": ");
        return scanner.nextLine();
    }

}