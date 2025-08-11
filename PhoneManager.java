import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PhoneManager {
    private List<MobilePhone> phones = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addNewPhone() {
        System.out.print("Nhập ID điện thoại: ");
        String id = scanner.nextLine();

        System.out.print("Nhập tên điện thoại: ");
        String name = scanner.nextLine();

        System.out.print("Nhập giá bán: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập nhà sản xuất: ");
        String manufacturer = scanner.nextLine();

        MobilePhone mobilephone = new MobilePhone(id, name, price, quantity, manufacturer);
        phones.add(mobilephone);

        System.out.println(" Đã thêm mới điện thoại thành công!");
    }

    public void displayAllPhones() {
        if (phones.isEmpty()) {
            System.out.println("Danh sách trống!");
        } else {
            for (MobilePhone p : phones) {
                System.out.println(p);
            }
        }
    }

    public void deletePhone() {
        System.out.println("Nhập ID điện thoại cần xóa");
        String id = scanner.nextLine();

        MobilePhone phoneToRemove = null;
        for (MobilePhone phone : phones) {
            if (phone.getID().equals(id)) {
                phoneToRemove = phone;
                break;
            }
        }

        if (phoneToRemove != null) {
            phones.remove(phoneToRemove);
            System.out.println("Xóa điện thoại thành công!");
        } else {
            System.out.println("Không tìm thấy điện thoại với ID: " + id);
        }
    }

    public void viewPhones() {
        if (phones.isEmpty()) {
            System.out.println("Danh sách điện thoại hiện đang trống.");
            return;
        }

        System.out.println("Danh sách điện thoại:");
        System.out.println("ID\tTên điện thoại\tGiá bán\tSố lượng\tNhà sản xuất");
        for (MobilePhone phone : phones) {
            System.out.printf("%s\t%s\t%.2f\t%d\t%s\n",
                    phone.getID(),
                    phone.getPhoneName(),
                    phone.getSellingPrice(),
                    phone.getQuantity(),
                    phone.getManufacturer());
        }
    }

    public void searchPhoneByName() {
        System.out.print("Nhập tên hoặc một phần tên điện thoại cần tìm: ");
        String keyword = scanner.nextLine().toLowerCase();

        List<MobilePhone> foundPhones = new ArrayList<>();

        for (MobilePhone phone : phones) {
            if (phone.getPhoneName().toLowerCase().contains(keyword)) {
                foundPhones.add(phone);
            }
        }

        if (foundPhones.isEmpty()) {
            System.out.println("Không tìm thấy điện thoại nào phù hợp với từ khóa: " + keyword);
        } else {
            System.out.println("Kết quả tìm kiếm:");
            System.out.println("ID\tTên điện thoại\tGiá bán\tSố lượng\tNhà sản xuất");
            for (MobilePhone phone : foundPhones) {
                System.out.printf("%s\t%s\t%.2f\t%d\t%s\n",
                        phone.getID(),
                        phone.getPhoneName(),
                        phone.getSellingPrice(),
                        phone.getQuantity(),
                        phone.getManufacturer());
            }
        }
    }

}