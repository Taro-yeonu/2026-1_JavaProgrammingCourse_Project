import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class KioskFrame extends JFrame{
    
    private DefaultTableModel cartTableModel; // 표 데이터를 관리하는 모델
    private JTable cartTable;                 // 실제 화면에 보여지는 표
    private JLabel totalLabel;
    private Kiosk kiosk;

    private final Color navy = new Color(52, 73, 94);    
    private final Color gray = new Color(245, 247, 250); 
    private final Color gold = new Color(243, 194, 70);     

    public KioskFrame() { 
        kiosk= new Kiosk();
        
        setTitle("Dankook Cafe Kiosk");       // 프레임 설정
        setSize(900,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane tabbedPane = new JTabbedPane();    // 상단에 커피&디저트 탭 있는 tabbedpane 설정 
        tabbedPane.addTab("음료", createMenuPanel("음료"));  // 커피&디저트 탭 별 패널 생성
        tabbedPane.addTab("디저트", createMenuPanel("디저트"));
        add(tabbedPane, BorderLayout.CENTER); 

        JPanel southPanel = new JPanel(new BorderLayout());  // 하단에 장바구니와 현재 총 결제 금액 들어갈 패널 생성 

        String[] columnNames = {"메뉴명", "상세 옵션", "수량", "금액"};
        // 장바구니 표 관리 모델
        cartTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // 더블클릭 수정 방지
            }
        };
        
        // 장바구니 표 속성
        cartTable = new JTable(cartTableModel);
        cartTable.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        cartTable.setRowHeight(30);
        cartTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // 하나씩만 선택 가능
        
        // 표 칸 너비 조절
        cartTable.getColumn("메뉴명").setPreferredWidth(120);
        cartTable.getColumn("상세 옵션").setPreferredWidth(120);
        cartTable.getColumn("수량").setPreferredWidth(50);
        cartTable.getColumn("금액").setPreferredWidth(100);

        // 표 디자인
        cartTable.setShowVerticalLines(false);   
        cartTable.setShowHorizontalLines(true);  
        cartTable.setGridColor(new Color(230, 230, 230)); 
        cartTable.setIntercellSpacing(new Dimension(0, 0));
        cartTable.setBackground(Color.WHITE);
        
        // 표 헤더 글자&색상 설정
        cartTable.getTableHeader().setFont(new Font("맑은 고딕", Font.BOLD, 18));
        cartTable.getTableHeader().setBackground(navy); 
        cartTable.getTableHeader().setForeground(Color.WHITE);  

        JScrollPane scrollPane = new JScrollPane(cartTable, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.getViewport().setBackground(Color.WHITE); // 스크롤 뒷배경도 하얗게
        scrollPane.setPreferredSize(new Dimension(0, 250)); 
        southPanel.add(scrollPane, BorderLayout.CENTER);

        // 총 결제금액 & 삭제 결제 버튼 들어갈 제어 패널
        JPanel controlPanel = new JPanel(new BorderLayout());  
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
        //버튼 패널
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0)); 
        JButton btnDelete = new JButton("선택 삭제"); // 버튼 생성
        JButton btnClear = new JButton("전체 비우기");
        JButton btnPay = new JButton("결제하기");

        btnDelete.addActionListener(e -> deleteSelected());  // 선택삭제 버튼 눌리면 선택 삭제 로직으로
        btnClear.addActionListener(e -> {                    // 전체 비우기 버튼 눌리면 kiosk가 전체 비우기
            kiosk.clearCart(); // ArrayList 전체 비우기
            updateCartScreen(); // 장바구니 화면 갱신
        });
        btnPay.addActionListener(e -> processPayment());    // 결제하기 버튼 눌리면 최종 결제 로직으로
        
        // 버튼 디자인
        Font btnFont = new Font("맑은 고딕", Font.BOLD, 18);
        btnDelete.setFont(btnFont); btnClear.setFont(btnFont); btnPay.setFont(btnFont);
        btnDelete.setBackground(Color.WHITE); btnClear.setBackground(Color.WHITE); btnPay.setBackground(gold);
       
        buttonPanel.add(btnDelete); buttonPanel.add(btnClear); buttonPanel.add(btnPay); 
        controlPanel.add(buttonPanel, BorderLayout.WEST);

        // 총 결제 금액 라벨
        totalLabel = new JLabel("총 결제 금액: 0원");  
        totalLabel.setFont(new Font("맑은 고딕", Font.BOLD, 30));
        controlPanel.add(totalLabel, BorderLayout.EAST);

        southPanel.add(controlPanel, BorderLayout.SOUTH); // 제어패널을 하단에 부착
        add(southPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }

    // 탭 별 메뉴패널 생성기
    private JPanel createMenuPanel(String category) {
        JPanel panel = new JPanel(new GridLayout(3,3, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10,300 , 10, 300));
        panel.setBackground(gray);

        // 음료 메뉴 버튼 생성해서 추가
        if (category.equals("음료")) {
            panel.add(createMenuButton("아메리카노", 4000, "images/americano.jpg", true));
            panel.add(createMenuButton("카페라떼", 4500, "images/latte.jpg", true));
            panel.add(createMenuButton("카페모카", 5000, "images/mocha.jpg", true));
            panel.add(createMenuButton("카푸치노", 5000, "images/capuccino.jpg", true));
            panel.add(createMenuButton("카라멜 마키아또", 6000, "images/caramel.jpg", true));
            panel.add(createMenuButton("아이스티", 3000, "images/icedtea.jpg", true));
            panel.add(createMenuButton("녹차라떼", 6000, "images/matchalatte.jpg", true));
            panel.add(createMenuButton("망고 스무디", 5000, "images/mangosmoothie.jpg", true));
            panel.add(createMenuButton("초콜릿 프라푸치노", 5000, "images/frappuccino.jpg", true));
            // 디저트 메뉴 버튼 생성해서 추가
        } else if (category.equals("디저트")) {
            panel.add(createMenuButton("치즈케이크", 6000, "images/cheesecake.png", false));
            panel.add(createMenuButton("초코쿠키", 3000, "images/chcookie.png", false));
            panel.add(createMenuButton("와플", 5000, "images/waffle.png", false));
            panel.add(createMenuButton("초코케이크", 6000, "images/chococake.png", false));
            panel.add(createMenuButton("팥빙수", 7000, "images/bingsu.png", false));
            panel.add(createMenuButton("감자빵", 3000, "images/potato.png", false));
            panel.add(createMenuButton("소금빵", 3000, "images/saltbread.png", false));
            panel.add(createMenuButton("소프트 아이스크림", 2500, "images/icecream.png", false));
            panel.add(createMenuButton("단팥빵", 3000, "images/redbean.png", false));
        }
        return panel;
    }

    //메뉴 버튼 생성기
    private JButton createMenuButton(String name, int price, String imagePath, boolean isDrink) {
        JButton button = new JButton("<html><center>" + name + "<br>￦" + price + "</center></html>");
        
        try {
            //이미지 불러오기
            ImageIcon originalIcon = new ImageIcon(imagePath);
            //이미지 크기 조정
            Image img = originalIcon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(img));
            // 사진 글자 정렬
            button.setVerticalTextPosition(SwingConstants.BOTTOM);
            button.setHorizontalTextPosition(SwingConstants.CENTER);
            button.setIconTextGap(10);
            
        } catch (Exception e) {
            System.out.println("이미지를 찾을 수 없습니다: " + imagePath);
        }
        // 버튼 디자인
        button.setBackground(Color.WHITE); 
        button.setBorder(BorderFactory.createLineBorder(new Color(215, 220, 225), 1));   

        // 클릭시 선택한 메뉴의 카테고리별 팝업 로직 연결
        button.addActionListener(e -> {
            if (isDrink) {
                new DrinkOption(this, kiosk, name, price);
            } else {
                new DessertOption(this, kiosk, name, price);
            }
        });
        return button;
    }

    // 선택 삭제 기능 로직
    private void deleteSelected() {
        if (kiosk.getList().isEmpty()) { // 이미 비어있는 장바구니 라면
            JOptionPane.showMessageDialog(this, "비어있는 장바구니입니다.");
            return;
        }

        // 사용자가 JTable 표에서 몇 번째 행을 클릭했는지 인덱스를 가져와서 삭제
        int selectedRow = cartTable.getSelectedRow(); 
        
        if (selectedRow != -1) { 
            kiosk.removeCart(selectedRow); 
            updateCartScreen();              
        } else {
            JOptionPane.showMessageDialog(this, "삭제할 메뉴를 표에서 먼저 클릭(터치)해 주세요.");
        }
    }

    // 최종 결제 기능 로직
    private void processPayment() {
        if (kiosk.getList().isEmpty()) { // 비어있는 장바구니라면
            JOptionPane.showMessageDialog(this, "장바구니에 상품이 없습니다.");
            return;
        }
        int priceSum = kiosk.calculateTotal(); // arraylist 담당 kiosk 클래스에게 금액 계산 시키기
        int reply = JOptionPane.showConfirmDialog(this, // 결제 확인 팝업창
                "총 금액은 " + priceSum + "원입니다. 결제하시겠습니까?", 
                "결제 승인", JOptionPane.YES_NO_OPTION);
        
        if (reply == JOptionPane.YES_OPTION) {         // 정상 처리 팝업창
            JOptionPane.showMessageDialog(this, "결제가 정상 처리되었습니다.");
            kiosk.clearCart(); // 결제 완료 후 장바구니 초기화
            updateCartScreen();
        }
    }

    // 실시간 장바구니 출력 업데이트 메커니즘 
    public void updateCartScreen() {
        cartTableModel.setRowCount(0); // 표 데이터 전부 삭제
        
        ArrayList<Menu> currentList = kiosk.getList(); 
        
        for (Menu m : currentList) {
            // 표 한 줄에 들어갈 데이터를 배열로 묶어서 추가
            Object[] rowData = {
                m.getName(),         // 메뉴 클래스에서 정의된 필드값 반환 메소드들 활용
                m.getOptionString(), // 자식 클래스에서 정의된 옵션 문자열
                m.getQuantity() + "개",
                m.getTotalPrice() + "원"
            };
            cartTableModel.addRow(rowData);
        }
        // 총 결제금액 업데이트
        totalLabel.setText("총 결제 금액: " + kiosk.calculateTotal() + "원   ");
    }
    
    // 실행을 위한 메인 메소드
    public static void main(String[] args) {
        new KioskFrame();
    }
}
