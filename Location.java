import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Location extends JFrame {

    private Container c;
    private ImageIcon icon, logo;
    private JLabel label1, imgLabel;
    private Font f1, f2, f3, f4, f5, f6;
    private JComboBox<String> securityQsn, drink;
    private JButton btn3, btn4, btn5, btn6;
    private Cursor cursor;

    Location() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Foodish");
        this.setSize(1200, 600);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#F2F2F2"));

        // Icon
        icon = new ImageIcon(getClass().getResource("/images/logox.png"));
        this.setIconImage(icon.getImage());
 /* // bg pic 

logo = new ImageIcon(getClass().getResource("/images/slocation.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);
		*/
		
		
        // Fonts
        f1 = new Font("Segoe UI Black", Font.PLAIN, 35);
        f2 = new Font("Segoe UI Black", Font.PLAIN, 25);
        f4 = new Font("Segoe UI", Font.PLAIN, 25);
        f5 = new Font("Segoe UI", Font.PLAIN, 19);

        // Title
        label1 = new JLabel();
        label1.setText("SELECT Your Location");
        label1.setBounds(430, 65, 500, 50);
        label1.setFont(f1);
        c.add(label1);

        // Question
        label1 = new JLabel();
        label1.setText("LOCATION");
        label1.setBounds(430, 205, 500, 50);
        label1.setFont(f4);
        c.add(label1);

        String[] secQsn = { "Choose Location...", "Bashundhara", "Banasse", "Uttara" };
        securityQsn = new JComboBox<>(secQsn);
        securityQsn.setBounds(570, 215, 259, 30);
        securityQsn.setSelectedIndex(0);
        securityQsn.setFont(f5);
        securityQsn.setBackground(Color.white);
        c.add(securityQsn);

        // Answer
        label1 = new JLabel();
        label1.setText("BLOCK");
        label1.setBounds(430, 240, 500, 50);
        label1.setFont(f4);
        c.add(label1);

        String[] secAns = { "Select Block...", "Block 1", "Block 2", "Block 3" };
        drink = new JComboBox<>(secAns);
        drink.setBounds(570, 250, 260, 30);
        drink.setSelectedIndex(0);
        drink.setFont(f5);
        drink.setBackground(Color.white);
        c.add(drink);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        btn3 = new JButton("Cancel");
        btn3.setBounds(450, 300, 183, 50);
        btn3.setFont(f2);
        btn3.setCursor(cursor);
        btn3.setForeground(Color.WHITE);
        btn3.setBackground(Color.decode("#2E75B6"));
        c.add(btn3);

        btn4 = new JButton("Confirm");
        btn4.setBounds(649, 300, 183, 50);
        btn4.setFont(f2);
        btn4.setCursor(cursor);
        btn4.setForeground(Color.WHITE);
        btn4.setBackground(Color.decode("#2E75B6"));
        c.add(btn4);

        btn5 = new JButton("X");
        btn5.setBounds(1125, 15, 50, 30);
        btn5.setFont(f5);
        btn5.setCursor(cursor);
        btn5.setBackground(Color.decode("#C00000"));
        c.add(btn5);
		
		/*    // Back Button
    btn6 = new JButton("<");
    btn6.setBounds(80, 15, 50, 30);
    btn6.setFont(f5);
    btn6.setCursor(cursor);
    btn6.setForeground(Color.WHITE);
    btn6.setBackground(Color.decode("#C00000"));
    c.add(btn6);
	*/
	

    // Register Button
    btn4.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae) {
            setVisible(false);
            Home frame = new Home();
            frame.setVisible(true);
        }
    });

    

    // Exit Button
    btn5.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae) {
            System.exit(0);
        }
    });
	

 btn3.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae) {
            setVisible(false);
            Home frame = new Home();
            frame.setVisible(true);
        }
    });
	
	
 

  /*  // Back Button
    btn6.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent ae) {
            setVisible(false);
            Bergur frame = new Bergur();
            frame.setVisible(true);
        }
    }); */
}}


