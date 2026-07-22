import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class Admin2 extends JFrame
{

    JLabel l2,l3,l4,l5,l6,l7;
	   
	JTextField t1;
	   
	JButton b3,b5,b6,b7;
	   
	JPasswordField pa1;
	   
	JPanel P1,P2;

	JCheckBox c1;
	

    public Admin2 ()
    {
        super(" Admin2");
		this.setSize(700,450);
		setLocationRelativeTo(null);
		setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



    //creating two panel
        P1 = new JPanel();
        P1.setBounds(0,0,350,500);
        P1.setLayout(null);


		P2 = new JPanel();
        P2.setBounds(350,0,350,500);
        P2.setBackground(Color.decode("#6FD5C3"));
        P2.setLayout(null);


        l3 = new JLabel("New ID:");
        l3.setFont(new Font("Segoe UL Black",Font.BOLD,18));
        l3.setForeground(Color.black);
        l3.setBounds(400 ,80,250,20);
        P2.add(l3);
    
        t1 = new JTextField();
		t1.setFont(new Font("Serif",Font.PLAIN,19));
        t1.setBounds(400,110,200,30);
        P2.add(t1);
        


    //password
       l4 = new JLabel(" Password:");
	   l4.setFont(new Font("Segoe UL Black",Font.BOLD,18));
	   l4.setForeground(Color.black);
	   l4.setBounds(400,150,200,20);
	   P2.add(l4);
	   
	   pa1 = new JPasswordField();
	   pa1.setEchoChar('*');
	   pa1.setFont(new Font("Serif",Font.PLAIN,22));
	   pa1.setBounds(400,180,200,27);
	   P2.add(pa1);


        l2 = new JLabel("Pin Code:");
        l2.setFont(new Font("Segoe UL Black",Font.BOLD,18));
        l2.setForeground(Color.black);
        l2.setBounds(400 ,220,250,20);
        P2.add(l2);
    
        t1 = new JTextField();
		t1.setFont(new Font("Serif",Font.PLAIN,19));
        t1.setBounds(400,250,200,30);
        P2.add(t1);
        

        b3 = new JButton();
        b3.setIcon(new ImageIcon("image/return.png"));
        b3.setBounds(10, 370, 35, 35);
        b3.setForeground(Color.white);
        //b3.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b3.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
        P1.add(b3);
		


        b5 = new JButton();
        b5.setIcon(new ImageIcon("image/icon2.png"));
        b5.setBounds(605, 180, 25, 20);
        b5.setForeground(Color.white);
        b5.setFont(new Font("Segoe UI", Font.BOLD, 25));
       b5.setCursor(new Cursor(Cursor.HAND_CURSOR));
       b5.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
       b5.setFocusPainted(false);
       b5.setContentAreaFilled(false);
 
        P2.add(b5);
		
		

        b6 = new JButton();
        b6.setIcon(new ImageIcon("image/icon3.png"));
        b6.setBounds(605, 180, 25, 20);
        b6.setForeground(Color.black);
        b6.setFont(new Font("Segoe UI", Font.BOLD, 25));
		  b6.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
       b6.setCursor(new Cursor(Cursor.HAND_CURSOR));
	    b6.setFocusPainted(false);
		  b6.setContentAreaFilled(false);
     
        P2.add(b6);



         b7 = new JButton("Submit");
         b7.setBounds(550, 320, 120, 35); 
         P2.add(b7);



   

        l7 = new JLabel("New Admin Login ");
		l7.setFont(new Font("Serif",Font.BOLD,30));
		l7.setForeground(Color.black);
		l7.setBounds(400,30,500,28);
		P2.add(l7);









    //image
	   l5 = new JLabel(new ImageIcon(getClass().getResource("image/admin20.gif")));
	  
	   l5.setBounds(0,5,350,400);
	   P1.add(l5);

   


       this.add(P1);
	   this.add(P2);
       setVisible(true);


	 b5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b5) {
                    if (pa1.getEchoChar() != '\u0000') {
                        pa1.setEchoChar('\u0000');
                        b5.setVisible(false);
                        b6.setVisible(true);
                    }
                }
            }
        });

        b6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b6) {
                    pa1.setEchoChar((Character) UIManager.get("PasswordField.echoChar"));
                    pa1.setEchoChar((Character) UIManager.get("PasswordField.echoChar"));
                    b6.setVisible(false);
                    b5.setVisible(true);
                } else {
                }
            }
        });     
           b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
					Admin frame = new Admin();
                frame.setVisible(true);
            }
			});
	}
	
	public static void main(String [] args)
	{
		Admin2 r = new Admin2();
		r.setVisible(true);
	}
	  
}