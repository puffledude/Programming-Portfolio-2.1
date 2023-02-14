package src;
import java.util.Objects;
import java.util.Scanner;
public class ReportingIO {
    public static void main_menu(Reporting reporter){
        System.out.println("What would you like to do?");
        System.out.println("1: Create a new Auction House");
        System.out.println("2: Enter Item data");
        System.out.println("3: Get reporting statistics");
        Scanner input = new Scanner(System.in);
        System.out.println("Enter choice 1, 2 or 3");
        String get = input.nextLine();
        if (Objects.equals(get, "1")){

        }
    }

    public static void new_auction_house(Reporting reporter){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the name of the new Auction house");

    }
    public static void main(String[] args) {
        System.out.println("Welcome to the auction house system");
        Reporting reporter = new Reporting();
        main_menu(reporter);
    }
}
