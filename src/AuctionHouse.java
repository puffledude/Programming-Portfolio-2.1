package src;
import java.util.ArrayList; // Imports ArrayList class

public class AuctionHouse {

    /**
     * Constructor of the Auction house class
     * @param name Name of the Auction house
     */
    public AuctionHouse(String name){  // Constructor for AuctionHouse class
        setName(name);
        this.items = new ArrayList<>();
    }

    private String name;  // Defines name element
    private ArrayList<Item> items;  // Defines list of items

    public String getName() {
        return name;
    }  // Returns name

    public void setName(String name) {
        this.name = name;
    }  // Sets name

    public ArrayList<Item> getItems() {
        return items;
    }  // Returns full list of items
    public Item getItem(int index){
        return items.get(index);
    } // Returns an individual item
    public void setItems(ArrayList<Item> items) { // Sets Arraylist
        this.items = items;
    }
    public void addItem(Item new_item){this.items.add(new_item);}

    /**
     *
     * @return Returns the item with the highest price in the system.
     */

    public Item Highestprice() {
        Item highest = null;  //prevents errors where the array is empty and cannot return
        double max = 0;
        for (Item item: items) { // for every item in the list
            if(item.getPrice()>max){  // if the new items price is greater than the current max
                highest = item;
                max = item.getPrice();
            }

        }return highest;}


    /**
     * Gets the average price of all items sold in a given year
     * @param year The year you wish to find the average price for.
     * @return Returns the average as a double
     */

    public double Averageprice(int year){  // Gets average price of items in a given year
        double average;
        int length = items.size();  // gets length of the array list
        if (length == 0){  // if the number of items in the array is 0, return 0 as the average
            average = 0;
        }
        else{
            double total = 0; // total price of all items from a year
            int num = 0;  // number of elements
            for (Item item: items){ // for each element in the array, if an item was sold in the year given, it's price
                // is added to the total and num goes up by one
                if (item.getYear() == year){
                    total += item.getPrice();
                    num+=1;
                }
            }
            average = (total/ num);

        }

        return average;  // returns average
    }

    /**
     * Gets all items above a given price in the Auction house
     * @param amount The amount of which you wish to find all items sold above.
     * @return Returns an Arraylist with all items sold above the given amount.
     */
    public ArrayList<Item> Pricelist(double amount){ // Returns all items in an Arraylist above amount
        ArrayList<Item> price_list = new ArrayList<>();  // Create new Arraylist
        for (Item item: items){ // For any items with a price above amount, add to Arraylist
            if (item.getPrice() > amount){
                price_list.add(item);
            }
        }
        return price_list;  // Return Arraylist
    }

    /**
     * Returns the details of the Auction house and all the items withing it.
     * @return Returns string with the details of the Auction house and its items.
     */

    @Override
    public String toString() {
        return "AuctionHouse{" +
                "name='" + name + '\'' +
                ", items=" + items +
                '}';
    }
}


