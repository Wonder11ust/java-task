import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CoffeeShop {
    private ArrayList<Coffee> menu;
    private Queue<Order> orderQueue;
    private ArrayList<Order> orderHistory;

    public CoffeeShop(){
        menu = new ArrayList<>();
        orderQueue = new LinkedList<>();
        orderHistory = new ArrayList<>();
    }

    public void addCoffee(Coffee coffee){
        menu.add(coffee);
        System.out.println("Menu kopi berhasil ditambahkan");
    }

    public void listMenu(){
        if(menu.isEmpty()){
            System.out.println("Menu kosong");
        }else{
            for (Coffee c: menu){
                System.out.println("Kode: " + c.getCode());
                System.out.println("Nama: " + c.getName());
                System.out.println("Harga: Rp " + c.getPrice());
                System.out.println();
            }
        }
    }

    public Coffee findCoffeeByCode(String code){
        for(Coffee c:menu){
            if(c.getCode().equals(code)){
                System.out.println("Kopi: "+c.getName());
                return c;
            }
        }
        return null;
    }

    public void deleteCoffee(String code){
        Coffee found = findCoffeeByCode(code);
        if(found  != null){
            menu.remove(found);
            System.out.println("Data berhasil dihapus");
        }else{
            System.out.println("Tidak ada menu dengan kode "+code);
        }
    }

    public void addOrder(Order order){
        orderQueue.add(order);
        System.out.println("Pesanan masuk ke antrian");
    }

    public void proccessNextOrder(){
        if(orderQueue.isEmpty()){
            System.out.println("Tidak ada pesanan dalam antrian!");
        }else{
            Order current = orderQueue.poll();
            current.setStatus("selesai");
            orderHistory.add(current);
            System.out.println("Pesanan untuk "+ current.getCustomerName()+" telah diproses");
        }
    }

    public void showQueue(){
        if(orderQueue.isEmpty()){
            System.out.println("Antrian masih kosong");
        }else{
            System.out.println("==Antrian Pesanan==");
            for (Order ord: orderQueue){
                System.out.println("Customer "+ord.getCustomerName()+" - "+ord.getStatus());
                ord.listOrder();
                System.out.println();
            }
        }
    }

    public void showOrderHistory(){
        if(orderHistory.isEmpty()){
            System.out.println("Belum ada riwayat pesanan");
        }else{
            System.out.println("== Riwayat Pesanan ==");
            for (Order ord:orderHistory){
                System.out.println("Customer: "+ord.getCustomerName());
                ord.listOrder();
                System.out.println("Total: Rp"+ord.getTotalPrice());
                System.out.println();
            }
        }
    }

    public ArrayList<Coffee> getMenu() {
        return menu;
    }

    public Queue<Order> getOrderQueue() {
        return orderQueue;
    }

    public ArrayList<Order> getOrderHistory() {
        return orderHistory;
    }
}
