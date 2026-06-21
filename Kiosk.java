import java.util.ArrayList;

public class Kiosk {
    private ArrayList<Menu> list; 

    public Kiosk() {
        list = new ArrayList<>();  // 장바구니 ArrayList 생성
    }

    public void addCart(Menu menu) { // 메뉴 추가
        list.add(menu);
    }

    public void removeCart(int index) {  // 인덱스 받아서 메뉴 선택 삭제
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        }
    }
    public void clearCart() {  // 장바구니 비우기
        list.clear();
    }

    public int calculateTotal() {  // arraylist 순회하며 총 금액 더해가기
        int total = 0;
        for (Menu item : list) {
            total += (item.price*item.amount); 
        }
        return total;
    }

    public ArrayList<Menu> getList() { // kioskframe이 리스트 내용 가져가는 메소드
        return list;
    }
}
