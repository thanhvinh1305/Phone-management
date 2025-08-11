public class MobilePhone {
    private String ID;
    private String PhoneName;
    private double SellingPrice;
    private int Quantity;
    private String Manufacturer;

    public MobilePhone(){}

    public MobilePhone(String id, String name, double price, int quantity, String manufacturer) {
        this.ID = id;
        this.PhoneName = name;
        this.SellingPrice = price;
        this.Quantity = quantity;
        this. Manufacturer =  manufacturer;
    }

    public String getID() {
        return ID;
    }
    public void setID(String ID) {
        this.ID = ID;
    }
    public String getPhoneName() {
        return PhoneName;
    }

    public void setPhoneName(String PhoneName) {
        this.PhoneName = PhoneName;
    }
    public double getSellingPrice() {
        return SellingPrice;
    }

    public void setSellingPrice(double SellingPrice) {
        this.SellingPrice = SellingPrice;
    }

    public int getQuantity() {
        return Quantity;
    }
    public void setQuantity(int Quantity) {
        this.Quantity = Quantity;
    }

    public String getManufacturer() {
        return  Manufacturer;
    }
    public void setManufacturer(String Manufacturer) {
        this. Manufacturer =Manufacturer;
    }

    public String toString() {
        return ID + "," + PhoneName + "," + SellingPrice + "," + Quantity + "," + Manufacturer;
    }



}
