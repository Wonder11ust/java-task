import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
     ArrayList<Coffee> coffees = new ArrayList<>();

    public void addCoffee(String kode, String nama, int price){
        Coffee cf =  new Coffee(kode,nama,price);
        coffees.add(cf);
    }

     public void searchCoffee(String kode){
         listCoffee();
         boolean found = false;

         for (Coffee cf: coffees){
             if(cf.getCode().equals(kode)){
                 System.out.println("Kopi detail:");
                 System.out.println("Kode:"+cf.getCode());
                 System.out.println("Nama:"+cf.getName());
                 System.out.println("Harga:"+cf.getPrice());
                 found = true;
                 break;
             }
         }
         if(!found){
             System.out.println("Data tidak ditemukan");
         }
     }

    public void deleteCoffee(String kode){
        Coffee found = null;
        for (Coffee cf: coffees){
            if(cf.getCode().equals(kode)){
                found = cf;
                break;
            }
        }
        if(found != null){
//            System.out.println("Isi dari found:"+found);
            coffees.remove(found);
            System.out.println("Kopi "+ found.getName()+" berhasil dihapus");
        }else{
            System.out.println("kode tidak ditemukan");
        }

    }

    public Coffee cariKopi(String kode){
        for (Coffee cf:coffees){
            if(cf.getCode().equals(kode)){
                System.out.println("Detail:"+cf.getName());
                return cf;
            }
        }
        return null;
    }

     public void listCoffee(){
         for (Coffee cf: coffees){
             System.out.println("Kode:"+cf.getCode());
             System.out.println("Nama:"+cf.getName());
             System.out.println("Harga:"+cf.getPrice());
             System.out.println();
         }
     }
}
