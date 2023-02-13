package src;
import java.util.ArrayList; // Imports ArrayList class

public class AuctionHouse {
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
    public void setItem(Item item, int index){items.set(index, item);} // sets an individual item at thegiven index
    public void remItem(int index){items.remove(index);} // Removes an item from the list at the given index
    public void setItems(ArrayList<Item> items) { // Sets Arraylist
        this.items = items;
    }
    public void addItem(Item new_item){this.items.add(new_item);}

    private Item[] array_gen(ArrayList<Item> items){  // Private function that turns the array list into an array
        int length = items.size();  //gets length of arraylist
        return this.items.toArray(new Item[length]);  // returns array
    }

    public Item Highestprice() {
        Item highest = this.items.get(0);  // prevents errors where the array is empty and cannot return
        double max = highest.getPrice();
        Item[]  list =  array_gen(items);//turns the arraylist into an array
        for (Item item: list) { // for every item in the list
            if(item.getPrice()>max){  // if the new item is
                highest = item;
                max = item.getPrice();
            }

        }return highest;}

    public double Averageprice(int year){  // Gets average price of items in a given year
        double average;
        int length = items.size();  // gets length of the array list
        if (length == 0){  // if the number of items in the array is 0, return 0 as the average
            average = 0;
        }
        else{
            Item[]  list =  array_gen(items); // converts arraylist to array
            int total = 0; // total price of all items from a year
            int num = 0;  // number of elements
            for (Item item: list){ // for each element in the array, if an item was sold in the year given, it's price is
                // added to the total and num goes up by one
                if (item.getYear() == year){
                    total += item.getPrice();
                    num+=1;
                }
            }
            average = (total/ num);

        }

        return average;  // returns average
    }
    public Item[] Pricelist(double amount){
        Item[]  list =  array_gen(items);  // Converts Array list into an array
        ArrayList<Item> price_list = new ArrayList<>();
        int num = 0;
        for (Item item: list){
            if (item.getPrice() > amount){
                price_list.add(item);
                num+=1;
            }
        }
        return price_list.toArray(new Item[num]);
    }


}


