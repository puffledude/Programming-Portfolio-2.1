package src;
import java.util.ArrayList; // Imports ArrayList class

public class AuctionHouse {
    private String name;  // Defines name element
    private ArrayList<Item> items;  // Defines list of items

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
        return items.get(index);
    }

    public void setItems(ArrayList<Item> items) {
        this.items = items;
    }

    public AuctionHouse(String name){
        setName(name);
        this.items = new ArrayList<>();
    }
}
