public class OrderItem {
    private Coffee coffee;
    private int quantity;

    public OrderItem(Coffee coffee, int quantity){
        this.coffee = coffee;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public Coffee getCoffee() {
        return coffee;
    }

    public void setCoffee(Coffee coffee) {
        this.coffee = coffee;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getSubtotal(){
        return this.quantity * coffee.getPrice();
    }



    public void displayItem(){
        System.out.println("Kopi:"+coffee.getName());
        System.out.println("Harga:"+coffee.getPrice());
        System.out.println("Jumlah:"+quantity);
        System.out.println("Subtotal:"+getSubtotal());
    }
}
