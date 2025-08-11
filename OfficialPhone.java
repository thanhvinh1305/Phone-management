public class OfficialPhone extends MobilePhone {
    private int WarrantyPeriod;
    private String WarrantyScope;
    public OfficialPhone() {
        super();
    }
    public OfficialPhone(String id, String name, double price, int quantity, String manufacturer,
                         int warrantyPeriod, String warrantyScope) {
        super(id, name, price, quantity, manufacturer);
        this.WarrantyPeriod = warrantyPeriod;
        this.WarrantyScope = warrantyScope;
    }

    public int getWarrantyPeriod() {
        return WarrantyPeriod;
    }

    public void setWarrantyPeriod(int warrantyPeriod) {
        this.WarrantyPeriod = warrantyPeriod;
    }

    public String getWarrantyScope() {
        return WarrantyScope;
    }

    public void setWarrantyScope(String warrantyScope) {
        this.WarrantyScope = warrantyScope;
    }
}
