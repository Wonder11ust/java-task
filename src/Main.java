import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Hello and welcome to the coffee shop!");
        Menu menu = new Menu();
        CoffeeShop cs = new CoffeeShop();
        Scanner sc = new Scanner(System.in);
       while(true){
           System.out.println("1. Add Coffee");
           System.out.println("2. Menu");
           System.out.println("3. Search Menu");
           System.out.println("4. Hapus Kopi");
           System.out.println("5. Lihat Subtotal");
           System.out.println("6. Proses Order Selanjutnya");
           System.out.println("7. Antrian");
           System.out.println("8.Riwayat Pesanan");
           System.out.println("9. Keluar");
           System.out.println("Pick:");
           int pick = sc.nextInt();
           sc.nextLine();
           switch (pick){
               case 1:
                   System.out.println("Input Kode:");
                   String kode = sc.nextLine();
                   System.out.println("Input Nama:");
                   String nama = sc.nextLine();
                   System.out.println("Input Harga:");
                   int price = sc.nextInt();
                   cs.addCoffee(new Coffee(kode,nama,price));
//                   menu.addCoffee(kode,nama,price);
                   break;
               case 2:
//                   menu.listCoffee();
                   cs.listMenu();
                   break;
               case 3:
                   System.out.println("Kode yang ingin dicari:");
                   String cf = sc.nextLine();
//                   menu.cariKopi(cf);
                   cs.findCoffeeByCode(cf);
//                   System.out.println(cs.getMenu());
                   break;
               case 4:
                   System.out.println("kode yang ingin dihapus:");
                   String code = sc.nextLine();
//                   menu.deleteCoffee(code);
                   cs.deleteCoffee(code);
                   break;

               case 5:
                   System.out.println("==Halaman Order==");
                   System.out.println("Nama customer:");
                   String cName = sc.nextLine();
                   Order order = new Order(cName,"pending");
                   while(true){

                       System.out.println("Kode Kopi:");
                       String cCode = sc.nextLine();

                       Coffee cffe = cs.findCoffeeByCode(cCode);
                       if(cffe == null){
                           System.out.println("Kopi tidak ada");
                           continue;
                       }
                       System.out.println("Jumlah Pesanan:");
                       int qtyOrder = sc.nextInt();
                       sc.nextLine();
                       OrderItem item = new OrderItem(cffe,qtyOrder);
                       order.addOrder(item);
//                       cs.addOrder(order);
                       System.out.println("Tambah pesanan?");
                       String lanjut = sc.nextLine();
                       if(lanjut.equalsIgnoreCase("tidak")|| lanjut.equalsIgnoreCase("t")){
                           break;
                       }
                   }
                   cs.addOrder(order);
                   System.out.println("Pesanan berhasil dibuat");
                   break;
               case 6:
                   cs.proccessNextOrder();
                   break;
               case 7:
                   cs.showQueue();
                   break;
               case 8:
                   cs.showOrderHistory();
                   break;
               case 9:
                   System.out.println("GG TY");
                   sc.close();
                   return;
               default:
                   System.out.println("Tidak ada pilihan");
                   sc.close();
                   return;
           }
       }

    }
}