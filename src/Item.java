package src;

public class Item {

    /**
     * @param lot String. Lot Number of the item
     * @param buyer String. The name of the buyer
     * @param price Double. The price the item was sold for. Cannot be negative
     * @param year Integer. The year the item was sold. Cannot be negatice
     * @param type String. The type of item that was sold. Either Painting, Sculpture or Furniture
     */


    //Constructor for Item class
    public Item(String lot, String buyer, double price, int year, String type){
        setLot(lot);  // Uses setter methods to ensure validation
        setBuyer(buyer);
        setPrice(price);
        setYear(year);
        setType(type);
    }

    private String lot;  // Defines the elements in the items
    private String buyer;
    private double price;
    private int year;
    private String type;

    public String getLot() {  // Gets lot element of an item
        return lot;
    }  // Getters and setters for the values in Items

    public void setLot(String lot) {  //Sets lot number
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

        if (price>0){ // If the price is less than 0, throw an exception
            this.price = price;
        }
        else {
            throw  new IllegalArgumentException();
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year>0){  // If the year is less than 0, throw an exception
            this.year = year;}

        else{
            throw new NumberFormatException();
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {  // Validation for Item Type
        String[] valid = {"Sculpture", "Painting", "Furniture"};
        boolean correct = false;
        for (String element: valid){  // If the string is in the array, it is valid
            if (element.equals(type)) {
                correct = true;
                break;
            }
        }
        if (correct){
            this.type = type;
        }
        else{  // If not valid, throw exception
            throw new NumberFormatException();
        }

    }

    /**
     * toString method to output the elements of the item.
     * @return Returns string containing the details of the items
     */
    @Override
    public String toString() {
        return "Item{" +
                "lot='" + lot + '\'' +
                ", buyer='" + buyer + '\'' +
                ", price=" + price +
                ", year=" + year +
                ", type='" + type + '\'' +
                '}';
    }


}
