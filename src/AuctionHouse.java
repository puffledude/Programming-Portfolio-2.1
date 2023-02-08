package src;
import java.util.ArrayList; // Imports ArrayList class

public class AuctionHouse {
    private String name;  // Defines name element
    private ArrayList<Item> items = new ArrayList<>();  // Defines list of items

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Item> getItems() {
        return items;
    }
    public Item getItem(int index){
        Item item = items.get(index);
        return item;
    }


    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }
}
