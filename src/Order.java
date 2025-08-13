import java.util.ArrayList;

public class Order {
    public ArrayList<OrderItem> oi;
    private String customerName;
    private String status;

    public String getCustomerName() {
        return customerName;
    }

    public ArrayList<OrderItem> getOi() {
        return oi;
    }

    public String getStatus() {
        return status;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setOi(ArrayList<OrderItem> oi) {
        this.oi = oi;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Order(String name, String status){
        this.oi = new ArrayList<>();
        this.customerName = name;
        this.status = status;
    }

    public void addOrder(OrderItem item){
        oi.add(item);
        System.out.println("Order item berhasil ditambahkan");
    }

    public int getTotalPrice()
    {
     int total = 0;
        for (int i = 0; i < oi.size(); i++) {
           total += oi.get(i).getSubtotal();
        }
        System.out.println("Total pembelian:"+total);
        return total;
    }

    public void listOrder(){
        System.out.println("total kopi:"+this.oi.size());
        for (OrderItem item:oi){
            System.out.println("quantity:"+item.getQuantity());
            System.out.println("coffee:"+item.getCoffee().getName());
            System.out.println("subtotal:"+item.getSubtotal());
        }
    }
}
