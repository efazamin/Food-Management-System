import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Bangladesh extends JFrame {

    private Container c;
    private ImageIcon icon, logo;
    private JLabel imgLabel;
    private Font f1;
    private JButton btn1, btn2, btn3, btn4, btn6, nBtn;
    private Cursor cursor;

    Bangladesh() {
        // Frame Layout
		this.setTitle("FOOSIDH");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1200, 600);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#F2F2F2"));

        // Icon
        icon = new ImageIcon(getClass().getResource("/images/logox.png"));
        this.setIconImage(icon.getImage());

        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 16);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // JButtons
        btn1 = new JButton("CHICKEN");
        btn1.setBounds(150, 440, 200, 50);
        btn1.setFont(f1);
        btn1.setCursor(cursor);
        btn1.setForeground(Color.WHITE);
        btn1.setBackground(Color.decode("#C00000"));
        c.add(btn1);

        btn2 = new JButton("BURGER");
        btn2.setBounds(380, 440, 200, 50);
        btn2.setFont(f1);
        btn2.setCursor(cursor);
        btn2.setForeground(Color.WHITE);
        btn2.setBackground(Color.decode("#2E75B6"));
        c.add(btn2);

        btn3 = new JButton("PIZZA");
        btn3.setBounds(610, 440, 200, 50);
        btn3.setFont(f1);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#2E75B6"));
        c.add(btn3);

        btn4 = new JButton("BIRYANI");
        btn4.setBounds(845, 440, 200, 50);
        btn4.setFont(f1);
        btn4.setCursor(cursor);
        btn4.setForeground(Color.WHITE);
        btn4.setBackground(Color.decode("#2E75B6"));
        c.add(btn4);

        // Back button
        btn6 = new JButton("<");
        btn6.setBounds(80, 15, 50, 30);
        btn6.setFont(f1);
        btn6.setCursor(cursor);
        btn6.setForeground(Color.WHITE);
        btn6.setBackground(Color.decode("#C00000"));
        c.add(btn6);

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);

        // Action Listener for Back button
        btn6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Home frame = new Home();
                frame.setVisible(true);
                setVisible(false);
            }
        });

        // Action Listeners for Food buttons
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                Chicken frame = new Chicken();
                frame.setVisible(true);
                setVisible(false);
            }
        });

        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                
                Bergur frame = new Bergur();
                frame.setVisible(true);
				setVisible(false);
            }
        });

        btn3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                
                Pizza frame = new Pizza();
                frame.setVisible(true);
				setVisible(false);
            }
        });

        btn4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                
                Biriyani frame = new Biriyani();
                frame.setVisible(true);
				setVisible(false);
            }
        });

        // Logo and Images
        logo = new ImageIcon(getClass().getResource("/images/Food.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);
}}

