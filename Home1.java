import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Home1 extends JFrame {

    private Container c;
    private ImageIcon icon, logo, hlogo;
    private JLabel label1, imgLabel;
    private Font f1, f2, f3;
    private JButton btn1, btn2, btn3, btn5, btn6, btn8, nBtn;
    private Cursor cursor;

    Home1() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("FOOSIDH");
        this.setSize(1200, 600);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#AFF2DD"));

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
        btn2.setBounds(250, 20, 100, 30);
        btn2.setFont(f2);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#C00000"));
        c.add(btn2);

        btn3 = new JButton("TAKEWAY");
        btn3.setBounds(530, 410, 100, 40);
        btn3.setFont(f2);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#C00000"));
        c.add(btn3);

        

        btn5 = new JButton("FOOD");
        btn5.setBounds(470, 35, 102, 30);
        btn5.setFont(f2);
        btn5.setCursor(cursor);
        btn5.setForeground(Color.WHITE);
        btn5.setBackground(Color.decode("#C00000"));
        c.add(btn5);

        btn6 = new JButton("DELIVERY");
        btn6.setBounds(750, 390, 130, 30);
        btn6.setFont(f2);
        btn6.setCursor(cursor);
        btn6.setForeground(Color.WHITE);
        btn6.setBackground(Color.decode("#C00000"));
        c.add(btn6);

        

       btn8 = new JButton("SET LOCATION");
btn8.setBounds(140, 470, 230, 50);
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

btn3.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        Country tr = new Country();
        tr.setVisible(true);
    }
});

hlogo = new ImageIcon(getClass().getResource("/images/home3.png"));
        imgLabel = new JLabel(hlogo);
        imgLabel.setBounds(0, 0, hlogo.getIconWidth(), hlogo.getIconHeight());
        c.add(imgLabel);



btn5.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        Bangladesh tr = new Bangladesh();
        tr.setVisible(true);
    }
});

// Let's Travel button
btn8.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        Country us = new Country();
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
