

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;


public class PaymentMethod extends JFrame implements ActionListener,MouseListener{
    JPanel panel, panel1, panel2;
    JLabel l1, l2, l3, l4;
    JButton b1, b2,btn2;
    JTextField number;
    JPasswordField p1;
    ImageIcon img,img1,img2;
    JToggleButton mobile,card;


    public PaymentMethod() {
        this.setVisible(true);
        this.setSize(850, 580);
        this.setTitle("Payment Method");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(400, 100);
        this.setResizable(false);

        panel = new JPanel();
        panel.setSize(850, 580);
        panel.setBackground(Color.decode("#FFFFFF"));
        panel.setLayout(null);


        l1 = new JLabel("Please select a payment method");
        l1.setBounds(130,45,590,40);
        l1.setFont(new Font("Segoe UI",Font.BOLD,35));
        l1.setForeground(Color.decode("#E0115F"));


        img = new ImageIcon("image/payment.jpeg");
        Image i1 = img.getImage().getScaledInstance(850,580,Image.SCALE_SMOOTH);
        ImageIcon i2 = new ImageIcon(i1);
        l2 = new JLabel(i2);
        l2.setBounds(0,0,850,580);

        l3 = new JLabel("Mobile Banking");
        l3.setBounds(135,130,190,23);
        l3.setFont(new Font("WHITE",Font.BOLD,20));
        l3.setForeground(Color.BLACK);
        this.add(l3);

        l3 = new JLabel("Make a payment via mobile banking");
        l3.setBounds(135,160,250,15);
        l3.setFont(new Font("WHITE",Font.PLAIN,13));
        l3.setForeground(Color.BLACK);
        this.add(l3);


        img1 = new ImageIcon("image/bkash2.png");
        Image i11 = img1.getImage().getScaledInstance(170, 50, Image.SCALE_SMOOTH);
        ImageIcon i22 = new ImageIcon(i11);

        mobile= new JToggleButton(i22);
        mobile.setBounds(135, 190, 290, 70);
        mobile.addActionListener(this);
        //mobile.setBorder(null);
        mobile.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(mobile);

        l4 = new JLabel("Debit / Credit Card");
        l4.setBounds(135,320,230,23);
        l4.setFont(new Font("WHITE",Font.BOLD,20));
        l4.setForeground(Color.BLACK);
        this.add(l4);

        l4 = new JLabel("Pay with a card");
        l4.setBounds(135,350,250,15);
        l4.setFont(new Font("WHITE",Font.PLAIN,13));
        l4.setForeground(Color.BLACK);
        this.add(l4);


        img2 = new ImageIcon("image/card.png");
        Image i111 = img2.getImage().getScaledInstance(170, 50, Image.SCALE_SMOOTH);
        ImageIcon i222 = new ImageIcon(i111);

        card = new JToggleButton(i222);
        card.setBounds(135, 380, 290, 70);
        card.addActionListener(this);
        //mobile.setBorder(null);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(card);

        btn2 = new JButton();
        btn2.setIcon(new ImageIcon("image/return.png"));
        btn2.setBounds(10, 500, 35, 35);
        btn2.setForeground(Color.white);
        btn2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(btn2);





        panel.add(mobile);
        panel.add(l1);
        panel.add(l2);
        this.add(panel);
		
		
		 btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Packges r = new  Packges  ();
                r.setVisible(true);
            }
		
			});
		
		
		
    }

      public static void main (String []args){
          PaymentMethod pm = new PaymentMethod();
            pm.setVisible(true);
        }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==mobile)
        {
            BkashPayment leoo = new BkashPayment();
            leoo.setVisible(true);
            dispose();
        }
        else if (e.getSource()==card)
        {
            paymentSystem leeo =new paymentSystem();
            leeo.setVisible(true);
            dispose();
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

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}

