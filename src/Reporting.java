package src;
import java.util.ArrayList;

public class Reporting {

    public Reporting(){
        this.Auctionhouses = new ArrayList<>();
    }
    private ArrayList<AuctionHouse> Auctionhouses;


    public ArrayList<AuctionHouse> getAuctionhouses() {
        return Auctionhouses;
    }

    public void setAuctionhouses(ArrayList<AuctionHouse> auctionhouses) {
        Auctionhouses = auctionhouses;
    }

    public void replaceAuctionhouse(AuctionHouse replacement, int index){
        this.Auctionhouses.set(index, replacement);
    }
    public void addAuctionHouse(AuctionHouse Ah){
        this.Auctionhouses.add(Ah);
    }


    /**
     * Gets the item that sold for the highest price across the whole system.
     * @return Returns an Item
     */
    public Item Highestrecorded(){
        int length = Auctionhouses.size();
        Item[] high_list = new Item[length];
        int num =0;
        for (AuctionHouse Ah: Auctionhouses){
            Item high = Ah.Highestprice();
            high_list[num] = high;
            num+=1;
        }
        Item Highest = high_list[0];
        for(Item highest: high_list){
            if(highest.getPrice()> Highest.getPrice()){
                Highest = highest;
            }
        }
        return  Highest;
    }

    /**
     *
     * @param year
     * @return
     */

    public AuctionHouse HighestAuctionhouse(int year){
        AuctionHouse highest = Auctionhouses.get(0);
        for (AuctionHouse ah: Auctionhouses){
            if (ah.Averageprice(year)> highest.Averageprice(year)){
                highest = ah;
            }
        }
        return highest;
    }
    public ArrayList<Item> Greaterthanlist(double amount){
        ArrayList<Item> items = new ArrayList<>();
        for (AuctionHouse ah: Auctionhouses){
            items.addAll(ah.Pricelist(amount));
        }
        return items;
    }

}
