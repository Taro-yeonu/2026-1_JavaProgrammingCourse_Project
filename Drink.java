public class Drink extends Menu{
    private String temperature; // 음료 카테고리만의 온도 옵션

    public Drink(String name, int price, int amount, String temperature){
        super(name, price, amount);

        this.temperature= temperature;
    }

    @Override
    public String getOptionString() {
        return temperature; 
    }

}

