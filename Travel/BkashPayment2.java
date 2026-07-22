

import javax.swing.*;
import java.awt.*;
import  java.awt.event.*;


public class BkashPayment2 extends JFrame implements ActionListener,MouseListener
{
    JPanel panel, panel1,panel2;
    JLabel l1, l2, l3, l4;
    JButton b1, b2;
    JTextField number;
    JPasswordField p1;
    ImageIcon img;
    JToggleButton Close,confrim,Resent;


    public BkashPayment2() {
        this.setVisible(true);
        this.setSize(800, 650);
        this.setTitle("Payment System");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocation(400, 100);
        this.setResizable(false);

        panel = new JPanel();
        panel.setSize(800, 650);
        panel.setBackground(Color.decode("#FFFFFF"));
        panel.setLayout(null);

        panel1 = new JPanel();
        panel1.setSize(800, 170);
        panel1.setBackground(Color.decode("#FFFFFF"));
        panel1.setLayout(null);

        panel2 = new JPanel();
        panel2.setSize(800, 650);
        panel2.setBackground(Color.decode("#E0115F"));
        panel2.setLayout(null);


        img = new ImageIcon("image/bkash.png");
        Image i1 = img.getImage().getScaledInstance(800,160,Image.SCALE_SMOOTH);
        ImageIcon i2 = new ImageIcon(i1);
        l1 = new JLabel(i2);
        l1.setBounds(0,0,800,160);

        l2 = new JLabel("Enter verification code sent to 01* ** *** ***");
        l2.setBounds(210,260,500,40);
        l2.setFont(new Font("WHITE",Font.PLAIN,20));
        l2.setForeground(Color.white);
        this.add(l2);


        number= new JTextField();
        number.setBounds(170,330,500,55);
        number.setBackground(Color.WHITE);
        panel.add(number);


        l3 = new JLabel("Didn't receive code?");
        l3.setBounds(310,410,150,15);
        l3.setFont(new Font("WHITE",Font.PLAIN,13));
        l3.setForeground(Color.white);
        this.add(l3);

        Resent = new JToggleButton("Resent");
        Resent.setBounds(415,410,100,15);
        Resent .setForeground(Color.WHITE);
        Resent.setBorder(null);
        Resent.setFont(new Font("WHITE",Font.BOLD,15));
      
        Resent.setCursor(new Cursor(Cursor.HAND_CURSOR));
        this.add(Resent);


        Close = new JToggleButton("CLOSE");
        Close.setBounds(0,556,400,70);
        Close .setForeground(Color.BLACK);
        Close.setFont(new Font("BLACK",Font.BOLD,20));
        Close .addMouseListener(this);
       
       Close  .setCursor(new Cursor(Cursor.HAND_CURSOR));
        this.add( Close);


        confrim = new JToggleButton("CONFIRM");
        confrim.setBounds(400,556,400,70);
        confrim.setForeground(Color.BLACK);
        confrim.setFont(new Font("BLACK",Font.BOLD,15));
       confrim.addActionListener(this);
        confrim.addMouseListener(this);
      
        confrim.setCursor(new Cursor(Cursor.HAND_CURSOR));
        this.add(confrim);


        panel1.add(l1);
        this.add(panel1);
        this.add(panel2);
        this.add(panel);
    }









    public static void main(String[] args) {
        BkashPayment2 b1 = new BkashPayment2();
        b1.setVisible(true);
    }






    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==confrim)
        {
            String leo = number.getText();
            if(leo.isEmpty())
            {
                JOptionPane.showMessageDialog(null,"Enter the 4 digit code","Warning!",2);
            }
            else
            {
                SuccessPayment leon = new SuccessPayment();
                leon.setVisible(true);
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
        if (e.getSource()==Close)
        {
            Close.setForeground(Color.RED);
        }
       else if (e.getSource()==confrim)
        {
            confrim.setForeground(Color.GREEN);
        }

    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource()==Close)
        {
            Close.setForeground(Color.BLACK);
        }
        else if (e.getSource()==confrim)
        {
            confrim.setForeground(Color.BLACK);
        }

    }
	
}
