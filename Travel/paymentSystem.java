

import javax.swing.*;
import javax.swing.border.EtchedBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
//import java.awt.event.ActionEvent;
//import java.awt.event.ActionListener;

public class paymentSystem extends JFrame implements ActionListener, MouseListener
 {

     JPanel panel1,panel2,panel3;
     JLabel l1,l2,l3, l4,image,l5,l6,l7,img1,img2;
     JButton b1,b2,b3;
     JTextField t1,t2,t3,t4;
     JPasswordField p1;
     ImageIcon imgg,img,immg;
     JFrame frame;
     Color cl;
     JToggleButton confirm,back,exit ;

    public paymentSystem() {

        setVisible(true);
        setTitle("Payment System");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(260,80);
        this.setResizable(false);

        panel1 = new JPanel();
        panel1.setBounds(400,0,500,650);
        panel1.setBackground(Color.decode("#6082B6"));
        panel1.setLayout(null);


        imgg = new ImageIcon("image/PaymentBackground.png");
        Image i1 = imgg.getImage().getScaledInstance(1000,700,Image.SCALE_SMOOTH);
        ImageIcon i2 = new ImageIcon(i1);
        image = new JLabel(i2);
        image.setBounds(0,0,1000,700);


        img = new ImageIcon("image/card.png");
        Image i11 = img.getImage().getScaledInstance(280,50,Image.SCALE_SMOOTH);
        ImageIcon i21 = new ImageIcon(i11);
        img1= new JLabel(i21);
        img1.setBounds(690,155,280,50);

        immg = new ImageIcon("image/visacard.png");
        Image i121 = immg.getImage().getScaledInstance(170,100,Image.SCALE_SMOOTH);
        ImageIcon i221 = new ImageIcon(i121);
        img2= new JLabel(i221);
        img2.setBounds(820,135,170,100);

        


        l1= new JLabel( "Complete Your Payment");
        l1.setBounds(310,50,550,70);
        l1.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,43));
        l1.setForeground(Color.decode("000000"));
        this.add(l1);

        l2= new JLabel( "We Accept Only");
        l2.setBounds(430,160,550,50);
        l2.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,33));
        l2.setForeground(Color.decode("#353935"));
        this.add(l2);

        l3= new JLabel( "Please Fillup Your Card Details Below:");
        l3.setBounds(430,210,550,50);
        l3.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,23));
        l3.setForeground(Color.decode("#353935"));
        this.add(l3);

        l4= new JLabel( "Card Holder Name  :");
        l4.setBounds(430,250,550,50);
        l4.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,20));
        l4.setForeground(Color.decode("#353935"));
        this.add(l4);

        t1 = new JTextField();
        t1.setBounds(650,260,200,30);
        t1.setBackground(Color.WHITE);
        this.add(t1);

        l5= new JLabel( "Enter Card Number :");
        l5.setBounds(430,290,550,50);
        l5.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,20));
        l5.setForeground(Color.decode("#353935"));
        this.add(l5);

        t2 = new JTextField();
        t2.setBounds(650,300,200,30);
        t2.setBackground(Color.WHITE);
        this.add(t2);

        l6= new JLabel( "Valid On :");
        l6.setBounds(430,330,550,50);
        l6.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,18));
        l6.setForeground(Color.decode("#353935"));
        this.add(l6);

        t3 = new JTextField();
        t3.setBounds(520,340,120,30);
        t3.setBackground(Color.WHITE);
        this.add(t3);


        l7= new JLabel( "CVC/CVV :");
        l7.setBounds(650,330,550,50);
        l7.setFont(new Font("Segoe UI",Font.ROMAN_BASELINE,16));
        l7.setForeground(Color.decode("#353935"));
        this.add(l7);

        t4 = new JTextField();
        t4.setBounds(730,340,120,30);
        t4.setBackground(Color.WHITE);
        this.add(t4);

        confirm = new JToggleButton("Confirm Payment");
        confirm.setBounds(560,450,190,35);
        confirm.setFocusable(false);
        confirm.addActionListener(this);
        confirm.addMouseListener(this);
        confirm.setBackground(Color.GREEN);
        confirm.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 16));
        confirm.setBorder(BorderFactory.createEtchedBorder(EtchedBorder.RAISED));
        confirm.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel1.add(confirm);


     /*   back = new JToggleButton("Back");
        back.setBounds(530,530,75,35);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.addActionListener(this);
        panel1.add(back);
		*/

        exit = new JToggleButton("Exit");
        exit.setBounds(705,530,75,35);
        exit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel1.add(exit);

       // panel1.add(img2);
        panel1.add(img1);
        panel1.add(image);
        this.add(panel1);
    }
 

    public static void main(String [] args) {
        paymentSystem p1=new paymentSystem();
        p1.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==confirm)
            {
                String m1 = t1.getText();
                String m2 = t2.getText();
                String m3 = t3.getText();
                String m4 = t4.getText();
            if(m1.isEmpty() || m2.isEmpty() || m3.isEmpty() || m4.isEmpty() )
            {
                JOptionPane.showMessageDialog(null,"Please fill all the Detalis");
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Your Payment has been Successful!");
               SuccessPayment  leeo = new SuccessPayment();
                leeo.setVisible(true);
                dispose();
            }
        }
     
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if( e.getSource()==confirm)
        {
            confirm.setForeground(Color.GREEN);
        }


    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource()==confirm)
        {
            confirm.setForeground(Color.BLACK);
        }

    }
}
