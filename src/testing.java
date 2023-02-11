import src.Item;
import src.AuctionHouse;
//import src.AuctionHouse;

public class testing {
    public static boolean price_test(){
        Item i1 = new Item("90182","Mr Stevens",
                450,2012,"Wardrobe" );
        Item i2 = new Item("435354", "Mrs Louis",600,
                2019,"Table");
        AuctionHouse new_inn = new AuctionHouse("New Inn Auctionhouse");
        new_inn.addItem(i1);
        new_inn.addItem(i2);
        Item highest = new_inn.Highestprice();
        boolean truth = false;
        if (highest.equals(i2)){
            truth = true;
        }
        return truth;
    }

    public static boolean average_test(){
        Item i1 = new Item("90182","Mr Stevens",
                450,2012,"Wardrobe" );
        Item i2 = new Item("435354", "Mrs Louis",600,
                2019,"Table");
        Item i3 = new Item("435354", "Mrs Louis", 400,2019,"Sculpture");
        AuctionHouse new_inn = new AuctionHouse("New Inn Auctionhouse");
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

    public static void main(String[] args) {
        System.out.println(price_test());
        System.out.println(average_test());
    }
}
