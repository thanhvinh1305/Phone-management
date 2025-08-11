import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<MobilePhone> phones = new ArrayList<>();
        OfficialPhone officialPhone = new OfficialPhone(
                "ID001", "Samsung Galaxy S23", 20000000, 10, "Samsung", 12, "Toàn quốc"
        );
        ImportedPhone importedPhone = new ImportedPhone(
                "ID002", "iPhone 14 Pro", 25000000, 5, "Apple", "Mỹ", "Mới"
        );


        phones.add(officialPhone);
        phones.add(importedPhone);
        for (MobilePhone phone : phones) {
            System.out.println(phone.toString());
        }
    }
}
