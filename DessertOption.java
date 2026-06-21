import javax.swing.*;
import java.awt.*;

public class DessertOption extends JDialog {
    public DessertOption(KioskFrame parent, Kiosk kiosk, String name, int price) {
        super(parent, "옵션", true);  
        setSize(300, 200);
        setLayout(new GridLayout(3, 1));
        
        // 데움 여부 선택 패널
        JPanel p1 = new JPanel();
        JCheckBox chkWarm = new JCheckBox("데우기");
        p1.add(chkWarm);
        
        // 수량 선택 패널
        JPanel p2 = new JPanel();
        Integer[] options = {1, 2, 3, 4, 5};
        JComboBox<Integer> qty = new JComboBox<>(options);
        p2.add(new JLabel("수량: ")); p2.add(qty);
        
        // 장바구니 추가 로직
        JButton btnAdd = new JButton("장바구니 추가");
        btnAdd.addActionListener(e -> {
            String heat_up = chkWarm.isSelected() ? "데우기" : "데우지 않기";
            int amount = (Integer) qty.getSelectedItem();

            Dessert orderItem = new Dessert(name, price, amount, heat_up);
            kiosk.addCart(orderItem); 
            
            parent.updateCartScreen(); 
            dispose();  
        });

        add(p1); add(p2); add(btnAdd);
        setLocationRelativeTo(parent);
        setVisible(true);
    }
}
    

