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

    private AuctionHouse[] array_gen(ArrayList<AuctionHouse> list){
        int length = list.size();
        return list.toArray(new AuctionHouse[length]);
    }

    public void addAuctionHouse(AuctionHouse Ah){
        this.Auctionhouses.add(Ah);
    }

    public Item Highestrecorded(){
        int length = Auctionhouses.size();
        AuctionHouse[]  list =  array_gen(Auctionhouses);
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
    public AuctionHouse HighestAuctionhouse(int year){
        AuctionHouse[] array = array_gen(Auctionhouses);
        AuctionHouse highest = array[0];
        for (AuctionHouse ah: array){
            if (ah.Averageprice(year)> highest.Averageprice(year)){
                highest = ah;
            }
        }
        return highest;
    }

}
