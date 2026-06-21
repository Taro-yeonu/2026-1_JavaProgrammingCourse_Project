import javax.swing.*;
import java.awt.*;

public class DrinkOption extends JDialog {
    public DrinkOption(KioskFrame parent, Kiosk kiosk, String name, int price) {
        super(parent, "옵션", true); 
        setSize(300, 250);
        setLayout(new GridLayout(3, 1));
        
        // 온도 선택 패널
        JPanel p1 = new JPanel();
        JRadioButton Hot = new JRadioButton("Hot");
        JRadioButton Ice = new JRadioButton("Ice");
        ButtonGroup bg = new ButtonGroup(); bg.add(Hot); bg.add(Ice);
        Hot.setSelected(true); 
        p1.add(new JLabel("온도: ")); p1.add(Hot); p1.add(Ice);
        
        // 수량 선택 패널
        JPanel p2 = new JPanel();
        Integer[] options = {1, 2, 3, 4, 5};
        JComboBox<Integer> qty = new JComboBox<>(options);
        p2.add(new JLabel("수량: ")); p2.add(qty);
        
        // 장바구니 추가 로직
        JButton btnAdd = new JButton("장바구니 추가");
        btnAdd.addActionListener(e -> {                    // 사용자가 선택 완료해서 버튼 클릭
            String temp = Hot.isSelected() ? "Hot" : "Ice";
            int amount = (Integer) qty.getSelectedItem();

            Drink orderItem = new Drink(name, price, amount, temp); // 메뉴 객체 생성해서
            kiosk.addCart(orderItem); // Kiosk가 ArrayList에 추가
            
            // KioskFrame에게 장바구니 출력 업데이트 명령
            parent.updateCartScreen(); 
            dispose(); // 팝업창 닫기
        });
        
        add(p1); add(p2); add(btnAdd);
        setLocationRelativeTo(parent); 
        setVisible(true);
    }
}

    

