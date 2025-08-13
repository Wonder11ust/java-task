public class Coffee {
    private String code;
    private String name;
    private int price;

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public Coffee(String code, String name, int price){
        this.code = code;
        this.name = name;
        this.price = price;
    }
}
