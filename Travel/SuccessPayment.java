


import javax.swing.*;
import javax.swing.border.EtchedBorder;
import java.awt.*;
import  java.awt.event.*;


public class  SuccessPayment extends JFrame  
 {
    JPanel panel, panel1;
    JLabel l1, l2, l3, l4;
    JButton b1, b2;
    JTextField t1, t2;
    JPasswordField p1;
    ImageIcon img;
    JToggleButton goback, exit;

    public SuccessPayment() {
        this.setVisible(true);
        this.setSize(800, 500);
        this.setTitle("Get Started");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(400, 100);
        this.setResizable(false);

        panel = new JPanel();
        panel.setSize(700, 850);
        panel.setBackground(Color.black);
        panel.setLayout(null);

        img = new ImageIcon("image/success.png");
        Image i1 = img.getImage().getScaledInstance(270, 230, Image.SCALE_SMOOTH);
        ImageIcon i2 = new ImageIcon(i1);
        l1 = new JLabel(i2);
        l1.setBounds(310, 50, 300, 230);


        goback = new JToggleButton("Next");
        goback.setBounds(440, 400, 90, 30);
        //goback.addActionListener(this);
        goback.setFocusable(false);
        goback.setBackground(Color.GREEN);
        goback.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 15));
        goback.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
        goback.setCursor(new Cursor(Cursor.HAND_CURSOR));
        goback.setForeground(Color.WHITE);
        panel.add(goback);

        exit = new JToggleButton("Exit");
        exit.setBounds(315, 400, 90, 30);
        //exit.addActionListener(this);
        exit.setFocusable(false);
        exit.setBackground(Color.GREEN);
        exit.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 15));
        exit.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
        exit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exit.setForeground(Color.WHITE);
        panel.add(exit);

        l2 = new JLabel("Your payment has been successful!");
        l2.setBounds(230, 260, 570, 80);
        l2.setFont(new Font("Segoe UI", Font.ROMAN_BASELINE, 29));
        l2.setForeground(Color.GREEN);
        panel.add(l2);



        l4 = new JLabel("Thank You!");
        l4.setBounds(350, 310, 570, 80);
        l4.setFont(new Font("Segoe UI", Font.ROMAN_BASELINE, 28));
        l4.setForeground(Color.WHITE);
        panel.add(l4);



        panel.add(l1);
        this.add(panel);
		
		  
		 
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });
		
	goback.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              Thankyou   r = new  Thankyou  ();
                r.setVisible(true);
            }
		
			});
		
		
		
		
		
    }

    public static void main(String[] args) {
        SuccessPayment sp = new SuccessPayment();
        sp.setVisible(true);
    }

}

