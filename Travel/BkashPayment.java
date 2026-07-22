

import javax.swing.*;
import java.awt.*;
import  java.awt.event.*;


public class  BkashPayment extends JFrame implements ActionListener,MouseListener 
{
    JPanel panel, panel1,panel2;
    JLabel l1, l2, l3, l4;
    JButton b1, b2;
    JTextField number;
    JPasswordField p1;
    ImageIcon img;
    JToggleButton close,confrim;


    public BkashPayment() {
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

        l2 = new JLabel("Your bKash Account number");
        l2.setBounds(270,270,300,40);
        l2.setFont(new Font("WHITE",Font.PLAIN,20));
        l2.setForeground(Color.white);
        this.add(l2);


        l3 = new JLabel("By clicking on Confirm, you are agreeing to the terms & conditions");
        l3.setBounds(192,410,480,40);
        l3.setFont(new Font("WHITE",Font.PLAIN,13));
        l3.setForeground(Color.white);
        this.add(l3);

        number= new JTextField();
        number.setBounds(200,330,400,55);
        number.setBackground(Color.WHITE);
        panel.add(number);


        close = new JToggleButton("CLOSE");
        close.setBounds(0,556,400,70);
        close.setForeground(Color.BLACK);
        close.setFont(new Font("BLACK",Font.BOLD,20));
        close.addMouseListener(this);
        
        close.setCursor(new Cursor(Cursor.HAND_CURSOR));
        this.add(close);


        confrim = new JToggleButton("CONFIRM");
        confrim.setBounds(395,556,410,70);
        confrim.setForeground(Color.BLACK);
        confrim.setFont(new Font("BLACK",Font.BOLD,20));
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
        BkashPayment p1 = new BkashPayment();
        p1.setVisible(true);
    }


 
       




    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == confrim)
        {
            String lm = number.getText();

            if (lm.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Enter your number","Warning!",2);
            }
            else {
                BkashPayment2 bp = new BkashPayment2();
                bp.setVisible(true);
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
        if (e.getSource()==close)
        {
            close.setForeground(Color.RED);
        }
        else if (e.getSource()==confrim)
        {
            confrim.setForeground(Color.GREEN);
        }

    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource()==close)
        {
            close.setForeground(Color.BLACK);
        }
        else if (e.getSource()==confrim)
        {
            confrim.setForeground(Color.BLACK);
        }

    }

}