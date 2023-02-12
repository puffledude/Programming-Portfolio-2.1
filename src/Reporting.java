package src;

import java.util.ArrayList;

public class Reporting {
    private ArrayList<AuctionHouse> Auctionhouses;
    public Reporting(){
        this.Auctionhouses = new ArrayList<>();
    }

    public ArrayList<AuctionHouse> getAuctionhouses() {
        return Auctionhouses;
    }

    public void setAuctionhouses(ArrayList<AuctionHouse> auctionhouses) {
        Auctionhouses = auctionhouses;
    }

    public void addAuctionHouse(AuctionHouse Ah){
        this.Auctionhouses.add(Ah);
    }

    public Item Highestrecorded(){
        int length = Auctionhouses.size();
        AuctionHouse[]  list =  this.Auctionhouses.toArray(new AuctionHouse[length]);

        Item[] high_list = new Item[length];
        int num =0;
        for (AuctionHouse Ah: list){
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
}
