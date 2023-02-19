package src;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;
public class ReportingIO {
    public static void main_menu(Reporting reporter){  // Main menu for users.
        System.out.println("What would you like to do?");
        System.out.println("1: Create a new Auction House");
        System.out.println("2: Enter Item data");
        System.out.println("3: Get reporting statistics");
        System.out.println("4: Exit");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter choice 1, 2,3 or 4");
        int get = 0;  // Initialises get
        try{
            get = Integer.parseInt(input.nextLine());  // If a valid input, move along
        }
        catch (NumberFormatException ex){
            System.out.println("Invalid input");
            main_menu(reporter);  // Loop back to main menu
        }

        if (Objects.equals(get, 1)){  // Depending on the input, a different choice can occur.
            new_auction_house(reporter);
        }
        else if (Objects.equals(get,2)){
            new_item(reporter);
        }
        else if (Objects.equals(get,3)){
            sub_menu(reporter);
        }

        else if (Objects.equals(get,4)){
            exit();
        }
        else {
            System.out.println("Invalid input");
            main_menu(reporter);
        }

    }

    public static void new_auction_house(Reporting reporter){  // Makes a new Auction-house
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the name of the new Auction house");
        String answer = input.nextLine();
        AuctionHouse new_ah = new AuctionHouse(answer);
        reporter.addAuctionHouse(new_ah);
        System.out.println("Auction house added");
        main_menu(reporter);
    }

    private static double item_price_get(){
        System.out.println("How much did the item sell for?");
        Scanner input = new Scanner(System.in);
        double price;
        try{
            price = Double.parseDouble(input.nextLine());
            if (price <0){
                throw new NumberFormatException();
            }
        }
        catch (NumberFormatException ex){
            System.out.println("Invalid input");
            price = item_price_get();
        }
        return price;
    }


    private static int item_year_get(){
        System.out.println("Enter the year the item was sold");
        Scanner input = new Scanner(System.in);
        int year;
        try{
            year = Integer.parseInt(input.nextLine());
            if (year <0){
                throw new NumberFormatException();
            }
        }
        catch (NumberFormatException ex){
            System.out.println("Invalid input");
            year = item_year_get();
        }
        return year;
    }

    private static String item_type_get(){
        System.out.println("What type was the item, it can either be a Painting, Sculpture or Furniture");
        ArrayList<String> valid = new ArrayList<>();
        valid.add("Painting");
        valid.add("Sculpture");
        valid.add("Furniture");
        Scanner input = new Scanner(System.in);
        String result;
        try{
            result = input.nextLine();
            if (!(valid.contains(result))){
                throw new IllegalArgumentException();
            }
        }
        catch (IllegalArgumentException ex){
            System.out.println("Invalid input, must be Painting, Sculpture or Furniture");
            result = item_type_get();
        }

        return  result;
    }
    public static void new_item(Reporting reporter){
        if (reporter.getAuctionhouses().size()==0){
            System.out.println("No auction houses in system. At least one is needed to " +
                    "add an item to");
            main_menu(reporter);
        }
        Scanner input = new Scanner(System.in);
        System.out.println("Which Auction house do you wish to add the item to?");
        int num = 1;
        for(AuctionHouse ah: reporter.getAuctionhouses()){
            System.out.println(num + " " + ah.getName());
            num+=1;
        }
        int result = 0;
        try{
            result = Integer.parseInt(input.nextLine());
        }
        catch (NumberFormatException ex){
            System.out.println("Invalid input");
            main_menu(reporter);
        }

        AuctionHouse chosen = reporter.getAuctionhouses().get(result-1);
        System.out.println("Enter lot number");
        String lot = input.next();
        System.out.println("Enter buyer");
        String buyer = input.next();
        double price = item_price_get();
        int year = item_year_get();
        String type = item_type_get();
        Item new_item = new Item(lot,buyer,price,year,type);
        chosen.addItem(new_item);
        reporter.replaceAuctionhouse(chosen,result-1);
        main_menu(reporter);
    }
    public static void sub_menu(Reporting reporter){
        if (reporter.getAuctionhouses().size() == 0){
            System.out.println("No auction houses to access");
            main_menu(reporter);
        }
        System.out.println("Which statistic would you like to see?");
        System.out.println("1: The auction house with the highest average price for a given year");
        System.out.println("2: The highest price item ever recorded");
        System.out.println("3: All items above a given price ever sold");
        System.out.println("4: Return to main menu");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter choice 1,2,3 or 4");
        int get = 0;
        try{
            get = Integer.parseInt(input.nextLine());
        }
        catch (NumberFormatException ex){
            System.out.println("Invalid input");
            sub_menu(reporter);
        }
        if (Objects.equals(get, 1)){
            average_price(reporter);
        }
        else if (Objects.equals(get,2)){
            highest_ever(reporter);
        }
        else if (Objects.equals(get,3)){
            greater_than(reporter);
        }

        else if (Objects.equals(get,4)){
            main_menu(reporter);
        }
        else {
            System.out.println("Invalid input");
            sub_menu(reporter);
        }
    }

    public static void average_price(Reporting reporter){
        System.out.println("Which year would you like to view?");
        int year = 0;
        Scanner input = new Scanner(System.in);
        try{
            year = Integer.parseInt(input.nextLine());
        }
        catch (NumberFormatException ex){
            System.out.println("invalid input");
            sub_menu(reporter);
        }
        AuctionHouse result = null;
        try{
            result = reporter.HighestAuctionhouse(year);
        }
        catch (IndexOutOfBoundsException ex){
            System.out.println("No items sold in that year");
            sub_menu(reporter);
        }
        System.out.println(result);
        sub_menu(reporter);
    }

    public static void highest_ever(Reporting reporter){
        Item highest = null;
        try {
            highest = reporter.Highestrecorded();
        }
        catch (IndexOutOfBoundsException ex){
            System.out.println("No items in any auction houses.");
            sub_menu(reporter);
        }
        assert highest != null;
        System.out.println(highest);
        sub_menu(reporter);
    }

    public static void greater_than(Reporting reporter){
        System.out.println("What is the minimum price for the search?");
        int amount = 0;
        Scanner input = new Scanner(System.in);
        try{
            amount = Integer.parseInt(input.nextLine());
        }
        catch (NumberFormatException ex){
            System.out.println("Invalid input");
        }
        System.out.println(reporter.Greaterthanlist(amount));
    }

    public static void exit(){
        System.out.println("Thank you for using the system.");
    }

    public static void main(String[] args) {
        System.out.println("Welcome to the auction house system");
        Reporting reporter = new Reporting();
        main_menu(reporter);
    }
}
