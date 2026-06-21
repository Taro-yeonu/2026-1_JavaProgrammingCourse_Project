public class Dessert extends Menu{
    private String heat_up; // 디저트 카테고리만의 데움 옵션


    public Dessert(String name, int price, int amount, String heat_up){
        super(name, price, amount);

        this.heat_up= heat_up;
    }

    @Override
    public String getOptionString() {
        return heat_up;
    }
    
}
