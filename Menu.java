public class Menu{

    protected String name;
    protected int price;
    protected int amount;

    public Menu(String name, int price, int amount){
        this.name= name;
        this.price= price;
        this.amount= amount;
    }

    public String getName(){
        return name;
    }

    public int getQuantity() {
        return amount;
    }

    public int getTotalPrice() {
        return price * amount;
    }

    // 오버라이딩용
    public String getOptionString() {
        return "";
    }
      
}
