import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Home extends JFrame {

    private Container c;
    private ImageIcon icon, logo, hlogo;
    private JLabel label1, imgLabel;
    private Font f1, f2, f3;
    private JButton btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, nBtn;
    private Cursor cursor;

    Home() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("FOOSIDH");
        this.setSize(1200, 600);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#AFF2DD"));
		
		// icon-logo
		icon = new ImageIcon(getClass().getResource("/images/logox.png"));
        this.setIconImage(icon.getImage());

        // Fonts
        f1 = new Font("Tahoma", Font.BOLD, 40);
        f2 = new Font("Segoe UI", Font.BOLD, 15);
        f3 = new Font("Segoe UI", Font.BOLD, 60);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // JButtons
      /*  btn1 = new JButton("HOME");
        btn1.setBounds(140, 20, 100, 30);
        btn1.setFont(f2);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#C00000"));
        c.add(btn1);*/

        btn2 = new JButton("ABOUT US");
        btn2.setBounds(200, 20, 120, 30);
        btn2.setFont(f2);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#C00000"));
        c.add(btn2);

        btn3 = new JButton("TAKEWAY");
        btn3.setBounds(400, 410, 120, 40);
        btn3.setFont(f2);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#C00000"));
        c.add(btn3);

        btn4 = new JButton("SIGN UP");
        btn4.setBounds(650, 20, 120, 30);
        btn4.setFont(f2);
        btn4.setCursor(cursor);
        btn4.setForeground(Color.WHITE);
        btn4.setBackground(Color.decode("#C00000"));
        c.add(btn4);

        btn5 = new JButton("FOOD");
        btn5.setBounds(350, 20, 120, 30);
        btn5.setFont(f2);
        btn5.setCursor(cursor);
        btn5.setForeground(Color.WHITE);
        btn5.setBackground(Color.decode("#C00000"));
        c.add(btn5);

        btn6 = new JButton("DELIVERY");
        btn6.setBounds(550, 410, 120, 40);
        btn6.setFont(f2);
        btn6.setCursor(cursor);
        btn6.setForeground(Color.WHITE);
        btn6.setBackground(Color.decode("#C00000"));
        c.add(btn6);

        btn7 = new JButton("LOG IN");
        btn7.setBounds(500, 20, 120, 30);
        btn7.setFont(f2);
        btn7.setCursor(cursor);
        btn7.setForeground(Color.WHITE);
        btn7.setBackground(Color.decode("#C00000"));
        c.add(btn7);

       btn8 = new JButton("SET LOCATION");
btn8.setBounds(90, 480, 230, 50);
btn8.setFont(f2);
btn8.setCursor(cursor);
btn8.setForeground(Color.WHITE);
btn8.setBackground(Color.decode("#C00000"));
c.add(btn8);

nBtn = new JButton("");
nBtn.setBounds(0, 0, 0, 0);
c.add(nBtn);

// Login/Home
/*btn1.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        Registration tr = new Registration();
        tr.setVisible(true);
    }
});*/

// Register / About Us
btn2.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        AboutUs us = new AboutUs();
        us.setVisible(true);
        setVisible(false);
    }
});

/*
btn3.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        Takeway tr = new Takeway();
        tw.setVisible(true);
    }
}); */

hlogo = new ImageIcon(getClass().getResource("/images/home3.png"));
        imgLabel = new JLabel(hlogo);
        imgLabel.setBounds(0, 0, hlogo.getIconWidth(), hlogo.getIconHeight());
        c.add(imgLabel);

btn4.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        Registration tr = new Registration();
        tr.setVisible(true);
    }
});

btn5.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        FoodMenu tr = new FoodMenu();
        tr.setVisible(true);
    }
});

// Let's Travel button
btn8.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        Location us = new Location();
        us.setVisible(true);
        setVisible(false);
    }
});

// Log In
btn7.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        Login us = new Login();
        us.setVisible(true);
        setVisible(false);
    }
});

// Admin Login
btn6.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        //AdminLogin us = new AdminLogin();
        //us.setVisible(true);
        //setVisible(false);
    }
});

}}
