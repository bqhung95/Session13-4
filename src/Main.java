import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static OrderManager orderManager = new OrderManager();

    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addOrder();
                    break;
                case 2:
                    updateOrder();
                    break;
                case 3:
                    deleteOrder();
                    break;
                case 4:
                    orderManager.display();
                    break;
                case 5:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn từ 1-5.");
            }

            System.out.println();
        }
    }

    private static void displayMenu() {
        System.out.println("**************** MENU QUẢN LÝ ĐƠN HÀNG ****************");
        System.out.println("1. Thêm đơn hàng");
        System.out.println("2. Sửa đơn hàng");
        System.out.println("3. Xóa đơn hàng");
        System.out.println("4. Hiển thị danh sách đơn hàng");
        System.out.println("5. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    private static int getChoice() {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                return choice;
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số từ 1-5: ");
            }
        }
    }

    private static void addOrder() {
        System.out.print("Nhập mã đơn hàng: ");
        String orderId = scanner.nextLine().trim();

        while (orderId.isEmpty()) {
            System.out.println("Vui lòng không để trống!");
            System.out.print("Nhập mã đơn hàng: ");
            orderId = scanner.nextLine().trim();
        }

        // Kiểm tra mã đơn hàng đã tồn tại
        if (orderManager.findOrderByOrderId(orderId) != -1) {
            System.out.println("Mã đơn hàng đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên khách hàng: ");
        String customerName = scanner.nextLine().trim();

        while (customerName.isEmpty()) {
            System.out.println("Vui lòng không để trống!");
            System.out.print("Nhập tên khách hàng: ");
            customerName = scanner.nextLine().trim();
        }

        Order newOrder = new Order(orderId, customerName);
        orderManager.add(newOrder);
    }

    private static void updateOrder() {
        // Hiển thị danh sách đơn hàng hiện tại
        orderManager.display();

        if (orderManager.findOrderByOrderId("") == -1) {
            System.out.println("Không có đơn hàng để sửa!");
            return;
        }

        System.out.print("Nhập mã đơn hàng cần sửa: ");
        String orderId = scanner.nextLine().trim();

        int index = orderManager.findOrderByOrderId(orderId);
        if (index == -1) {
            System.out.println("Không tìm thấy đơn hàng với mã: " + orderId);
            return;
        }

        System.out.print("Nhập tên khách hàng mới: ");
        String newCustomerName = scanner.nextLine().trim();

        while (newCustomerName.isEmpty()) {
            System.out.println("Vui lòng không để trống!");
            System.out.print("Nhập tên khách hàng mới: ");
            newCustomerName = scanner.nextLine().trim();
        }

        Order updatedOrder = new Order(orderId, newCustomerName);
        orderManager.update(index, updatedOrder);
    }

    private static void deleteOrder() {
        // Hiển thị danh sách đơn hàng hiện tại
        orderManager.display();

        if (orderManager.findOrderByOrderId("") == -1) {
            System.out.println("Không có đơn hàng để xóa!");
            return;
        }

        System.out.print("Nhập mã đơn hàng cần xóa: ");
        String orderId = scanner.nextLine().trim();

        int index = orderManager.findOrderByOrderId(orderId);
        if (index == -1) {
            System.out.println("Không tìm thấy đơn hàng với mã: " + orderId);
            return;
        }

        orderManager.delete(index);
    }
}