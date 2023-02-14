package src;

import java.util.ArrayList;
import java.util.Arrays;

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

//    private AuctionHouse[] array_gen(ArrayList<AuctionHouse> list){
//        int length = list.size();
//        return list.toArray(new AuctionHouse[length]);
//    }

    public void addAuctionHouse(AuctionHouse Ah){
        this.Auctionhouses.add(Ah);
    }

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
    public AuctionHouse HighestAuctionhouse(int year){
        AuctionHouse highest = Auctionhouses.get(0);
        for (AuctionHouse ah: Auctionhouses){
            if (ah.Averageprice(year)> highest.Averageprice(year)){
                highest = ah;
            }
        }
        return highest;
    }
//    public Item[] Greaterthanlist(double amount){
//        AuctionHouse[] array = array_gen(Auctionhouses);
//        ArrayList<Item> items = new ArrayList<>();
//        for (AuctionHouse ah: array){
//            Item[] per_ah = ah.Pricelist(amount);
//            items.addAll(Arrays.asList(per_ah));
//        }
//
//
//
//    }

}
