public class ImportedPhone extends MobilePhone {
    private String ImportCountry;
    private String Status;
    public ImportedPhone() {
        super();
    }
    public ImportedPhone(String id, String name, double price, int quantity, String manufacturer,
                         String importCountry, String status) {
        super(id, name, price, quantity, manufacturer);
        this.ImportCountry = importCountry;
        this.Status = status;
    }

    public String getImportCountry() {
        return ImportCountry;
    }

    public void setImportCountry(String importCountry) {
        this.ImportCountry = importCountry;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        this.Status = status;
    }
}
