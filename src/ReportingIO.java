package src;
import java.util.Objects;
import java.util.Scanner;
public class ReportingIO {
    public static void main_menu(Reporting reporter){
        System.out.println("What would you like to do?");
        System.out.println("1: Create a new Auction House");
        System.out.println("2: Enter Item data");
        System.out.println("3: Get reporting statistics");
        System.out.println("4: Exit");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter choice 1, 2,3 or 4");
        String get = input.nextLine();
        if (Objects.equals(get, "1")){
            new_auction_house(reporter);
        }
        else if (Objects.equals(get,"2")){

        }
    }

    public static void new_auction_house(Reporting reporter){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the name of the new Auction house");
        String answer = input.nextLine();
        AuctionHouse new_ah = new AuctionHouse(answer);
        reporter.addAuctionHouse(new_ah);
        System.out.println("Auction house added");
        main_menu(reporter);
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
        }

    }
    public static void main(String[] args) {
        System.out.println("Welcome to the auction house system");
        Reporting reporter = new Reporting();
        main_menu(reporter);
    }
}
