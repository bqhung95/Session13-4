import java.util.ArrayList;

class OrderManager implements Manage<Order> {
    private ArrayList<Order> orders;

    public OrderManager() {
        orders = new ArrayList<>();
        // Thêm dữ liệu mẫu ban đầu
        orders.add(new Order("OD0001", "Nguyễn Văn A"));
        orders.add(new Order("OD0002", "Trần Thị B"));
        orders.add(new Order("OD0003", "Lê Văn C"));
    }

    @Override
    public void add(Order item) {
        // Kiểm tra mã đơn hàng đã tồn tại chưa
        for (Order order : orders) {
            if (order.getOrderId().equalsIgnoreCase(item.getOrderId())) {
                System.out.println("Mã đơn hàng đã tồn tại!");
                return;
            }
        }
        orders.add(item);
        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    @Override
    public void update(int index, Order item) {
        if (index >= 0 && index < orders.size()) {
            orders.set(index, (Order) item);
            System.out.println("Đơn hàng đã được sửa thành công.");
        } else {
            System.out.println("Không tìm thấy đơn hàng để sửa!");
        }
    }
    @Override
    public void delete(int index) {
        if (index >= 0 && index < orders.size()) {
            orders.remove(index);
            System.out.println("Đơn hàng đã được xóa thành công.");
        } else {
            System.out.println("Không tìm thấy đơn hàng để xóa!");
        }
    }

    @Override
    public void display() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng trống!");
            return;
        }

        System.out.println("********** DANH SÁCH ĐƠN HÀNG **********");
        for (int i = 0; i < orders.size(); i++) {
            System.out.println((i + 1) + ". " + orders.get(i).toString());
        }
    }

    // Phương thức tìm kiếm đơn hàng theo mã
    public int findOrderByOrderId(String orderId) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId().equalsIgnoreCase(orderId)) {
                return i;
            }
        }
        return -1;
    }

    // Phương thức kiểm tra mã đơn hàng trống
    public boolean isOrderIdEmpty(String orderId) {
        return orderId == null || orderId.trim().isEmpty();
    }
}