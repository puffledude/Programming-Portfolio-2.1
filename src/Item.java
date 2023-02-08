package src;

public class Item {
    private String lot;
    private String buyer;
    private double price;
    private int year;
    private String type;

    public String getLot() {
        return lot;
    }

    public void setLot(String lot) {
        this.lot = lot;
    }

    public String getBuyer() {
        return buyer;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Item(String lot, String buyer, double price, int year, String type){
        setLot(lot);
        setBuyer(buyer);
        setPrice(price);
        setYear(year);
        setType(type);
    }
}
