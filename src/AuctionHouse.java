package src;
import java.util.ArrayList; // Imports ArrayList class

public class AuctionHouse {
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

    public Item Highestprice(){
        double max = 0;
        Item highest;
        items.forEach((item -> {
            if (item.getPrice() > max){
                 max = item.getPrice();
                 highest = item;
            }
        }));
        return highest;
    }

    public AuctionHouse(String name){  // Constructor for AuctionHouse class
        setName(name);
        this.items = new ArrayList<>();
    }
}
