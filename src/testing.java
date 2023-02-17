import src.Item;
import src.AuctionHouse;
import src.Reporting;

import java.util.ArrayList;
import java.util.Objects;

public class testing {
    static Item i1 = new Item("90182", "Mr Stevens",
            450, 2012, "Painting");
    static Item i2 = new Item("435354", "Mrs Louis", 600,
            2019, "Furniture");
    static Item i3 = new Item("435354", "Mrs Louis", 400,
            2019, "Sculpture");
    static Item i4 = new Item("4348378", "Mr Griffin", 700, 2019, "Painting");

    public static boolean item_test_lot_get() {
        return Objects.equals(i1.getLot(), "90182");
    }

    public static boolean item_test_lot_set() {
        boolean truth = false;
        Item i5 = new Item("654654", "Mr Stevens",
                450, 2012, "Painting");
        i5.setLot("12345");
        if (Objects.equals(i5.getLot(), "12345")) {
            truth = true;
        }
        return truth;
    }

    public static boolean item_test_buyer_get() {
        return Objects.equals(i1.getBuyer(), "Mr Stevens");
    }

    public static boolean item_test_buyer_set() {
        boolean truth = false;
        Item i5 = new Item("654654", "Mr Stevens",
                450, 2012, "Painting");
        i5.setLot("12345");
        if (Objects.equals(i5.getLot(), "12345")) {
            truth = true;
        }
        return truth;
    }

    public static boolean item_test_price_get() {
        boolean truth = false;
        if (i1.getPrice() == 450) {
            truth = true;
        }
        return truth;

    }

    public static boolean item_test_price_set() {
        boolean truth = false;
        Item i5 = new Item("654654", "Mr Stevens",
                450, 2012, "Painting");
        i5.setPrice(400);
        if (i5.getPrice() == 400) {
            truth = true;
        }
        return truth;
    }

    public static boolean item_test_year_get() {
        return i1.getYear() == 2012;
    }

    public static boolean item_test_year_set() {
        boolean truth = false;
        Item i5 = new Item("654654", "Mr Stevens",
                450, 2012, "Painting");
        i5.setYear(2021);
        if (i5.getYear() == 2021) {
            truth = true;
        }
        return truth;
    }

    public static boolean item_test_type_get() {
        return Objects.equals(i1.getType(), "Painting");
    }

    public static boolean item_test_type_set_true() {
        boolean truth = false;
        Item i5 = new Item("654654", "Mr Stevens",
                450, 2012, "Painting");
        i5.setType("Sculpture");
        if (Objects.equals(i5.getType(), "Sculpture")) {
            truth = true;
        }
        return truth;
    }
    public static boolean item_test_set_false(){
        boolean truth = false;
        Item i5 = new Item("654654", "Mr Stevens",
                450, 2012, "Painting");
        try{
            i5.setType("Panting");
        }
        catch (IllegalArgumentException ex){
            truth = true;
        }
        return truth;
    }

    public static boolean ah_test_name_get(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        return Objects.equals(new_inn.getName(), "New Inn Auction-house");
    }

    public static boolean ah_test_name_set(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.setName("New Town Auction-house");
        return Objects.equals(new_inn.getName(), "New Town Auction-house");
    }

    public static boolean ah_test_items_get(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        ArrayList<Item> items = new ArrayList<>();
        return Objects.equals(new_inn.getItems(), items);
    }

    public static boolean ah_test_items_set(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        ArrayList<Item> test = new ArrayList<>();
        test.add(i2);
        new_inn.setItems(test);
        return Objects.equals(new_inn.getItems(), test);
    }

    public static boolean ah_test_add_item(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        ArrayList<Item> test = new ArrayList<>();
        test.add(i1);
        return Objects.equals(new_inn.getItems(), test);
    }

    public static boolean ah_test_get_item(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        Item test = new_inn.getItem(0);
        return Objects.equals(test, i1);
    }

    public static boolean price_test(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        Item highest = new_inn.Highestprice();
        return highest.equals(i2);
    }

    public static boolean average_test(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        new_inn.addItem(i3);
        boolean truth = false;
        double average = new_inn.Averageprice(2019);
        if (average == 500){
            truth = true;
        }
        return truth;
    }
    public static boolean list_test(){
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        new_inn.addItem(i3);
        ArrayList<Item> test = new ArrayList<>();
        test.add(i1);
        test.add(i2);
        ArrayList<Item> result = new_inn.Pricelist(400);
        return result.equals(test);
    }

    public static boolean All_time_highest(){
        Reporting reporter = new Reporting();
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        AuctionHouse old_time = new AuctionHouse("Old Timer Auction-house");
        old_time.addItem(i3);
        reporter.addAuctionHouse(new_inn);
        reporter.addAuctionHouse(old_time);
        Item result = reporter.Highestrecorded();
        return result.equals(i2);
    }

    public static boolean Highauctiontest(){
        Reporting reporter = new Reporting();
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        AuctionHouse old_time = new AuctionHouse("Old Timer Auction-house");
        old_time.addItem(i3);
        old_time.addItem(i4);
        reporter.addAuctionHouse(new_inn);
        reporter.addAuctionHouse(old_time);
        return reporter.HighestAuctionhouse(2019).equals(new_inn);
    }

    public static boolean Greateralltest(){
        Reporting reporter = new Reporting();
        AuctionHouse new_inn = new AuctionHouse("New Inn Auction-house");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        AuctionHouse old_time = new AuctionHouse("Old Timer Auction-house");
        old_time.addItem(i3);
        old_time.addItem(i4);
        reporter.addAuctionHouse(new_inn);
        reporter.addAuctionHouse(old_time);
        boolean truth = false;
        ArrayList<Item> test = new ArrayList<>();
        test.add(i2);
        test.add(i4);
        ArrayList<Item> result = reporter.Greaterthanlist(500);
        if (result.equals(test)){
            truth = true;
        }
        return truth;

    }

    public static void main(String[] args) {
        System.out.println("Item tests");
        System.out.println("Lot getter: "+item_test_lot_get());
        System.out.println("Lot setter: "+item_test_lot_set());
        System.out.println("Buyer getter: "+item_test_buyer_get());
        System.out.println("Buyer setter: "+item_test_buyer_set());
        System.out.println("Price getter: "+item_test_price_get());
        System.out.println("Price setter: "+item_test_price_set());
        System.out.println("Year getter: "+item_test_year_get());
        System.out.println("Year setter: "+item_test_year_set());
        System.out.println("Type getter: "+item_test_type_get());
        System.out.println("Type when input is correct: "+item_test_type_set_true());
        System.out.println("Type when input is incorrect: "+item_test_set_false());
        System.out.println("Auction house tests");
        System.out.println("Name getter: "+ah_test_name_get());
        System.out.println("Name setter: "+ah_test_name_set());
        System.out.println("Item getter: "+ah_test_items_get());
        System.out.println("Item setter: "+ah_test_items_set());
        System.out.println("Adding items: "+ ah_test_add_item());
        System.out.println("Get an individual item: "+ ah_test_get_item());
        System.out.println("Get highest item from an Auction-house: "+price_test());
        System.out.println("Get the average price of a year from an Auction-house: "+average_test());
        System.out.println("Get the list of all items in an Auction-house higher than a given price: "+list_test());
        System.out.println("Reporting tests");
        System.out.println("Get the item that sold for the highest price from all Auction-houses: "+All_time_highest());
        System.out.println("Get the auction house with the highest average price for a given year: "+Highauctiontest());
        System.out.println("Get a list of all items above a given price from all Auction-houses: "+Greateralltest());
    }
}
