import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;


public class ForgotPass extends JFrame
{

    JLabel l2,l3,l4,l5,l6,l7;
	   
	JTextField t1;
	   
	JButton b2,b3,b5,b6;
	   
	JPasswordField pa1;
	   
	JPanel P1,P2;

	JCheckBox c1;
	

    public ForgotPass ()
    {
        super(" ForgotPass");
		this.setSize(750,500);
		setLocationRelativeTo(null);
		setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



    //creating two panel
        P1 = new JPanel();
        P1.setBounds(0,0,350,500);
        P1.setLayout(null);


		P2 = new JPanel();
        P2.setBounds(350,0,350,500);
        P2.setBackground(Color.decode("#abddfc"));
 
        P2.setLayout(null);


    
        l2 = new JLabel("Recovery Password");
		l2.setFont(new Font("Serif",Font.BOLD,30));
		l2.setForeground(Color.black);
		l2.setBounds(420,30,500,28);
		P2.add(l2);

      
    //mobile number
        l3 = new JLabel("User Name:");
        l3.setFont(new Font("Serif",Font.PLAIN,25));
        l3.setForeground(Color.black);
        l3.setBounds(400 ,85,250,20);
        P2.add(l3);
    
        t1 = new JTextField();
		t1.setFont(new Font("Serif",Font.PLAIN,19));
        t1.setBounds(400,120,250,27);
        P2.add(t1);
        


    //password
       l4 = new JLabel("New Password:");
	   l4.setFont(new Font("Serif",Font.PLAIN,25));
	   l4.setForeground(Color.black);
	   l4.setBounds(400,240,250,20);
	   P2.add(l4);
	   
	   pa1 = new JPasswordField();
	   pa1.setEchoChar('*');
	   pa1.setFont(new Font("Serif",Font.PLAIN,22));
	   pa1.setBounds(400,273,250,27);
	   P2.add(pa1);



	   

	   b2 = new JButton("Retrieve Password");
	   b2.setFont(new Font("Serif",Font.BOLD,22));
	   b2.setForeground(Color.BLUE);
	   //b2.setBackground(new Color(102,140,208));
	   b2.setBounds(420,330,260,35); 
	   b2.setForeground(Color.decode("#318CE7"));
       b2.setOpaque(true);
	  //b2.addActionListener(this);
       P2.add(b2);


        b3 = new JButton();
        b3.setIcon(new ImageIcon("image/return.png"));
        b3.setBounds(10, 400, 35, 35);
        b3.setForeground(Color.white);
        //b3.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b3.setCursor(new Cursor(Cursor.HAND_CURSOR));
    
        P1.add(b3);
		
    



        l6 = new JLabel("Recovery Email:");
        l6.setBounds(400, 160, 250, 30);
        l6.setForeground(Color.black);
        l6.setFont(new Font("Segoe UI", Font.PLAIN, 25));
        P2.add(l6);






        t1 = new JTextField();
		t1.setFont(new Font("Serif",Font.PLAIN,20));
        t1.setBounds(400,200,250,27);
        P2.add(t1);
     


        b5 = new JButton();
        b5.setIcon(new ImageIcon("image/icon2.png"));
        b5.setBounds(653, 273, 25, 20);
        b5.setForeground(Color.white);
        b5.setFont(new Font("Segoe UI", Font.BOLD, 25));
       b5.setCursor(new Cursor(Cursor.HAND_CURSOR));
       b5.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
       b5.setFocusPainted(false);
       b5.setContentAreaFilled(false);
 
        P2.add(b5);
		
		

        b6 = new JButton();
        b6.setIcon(new ImageIcon("image/icon3.png"));
        b6.setBounds(653, 273, 25, 20);
        b6.setForeground(Color.black);
        b6.setFont(new Font("Segoe UI", Font.BOLD, 25));
		  b6.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
       b6.setCursor(new Cursor(Cursor.HAND_CURSOR));
	    b6.setFocusPainted(false);
		  b6.setContentAreaFilled(false);
     
        P2.add(b6);




    //image
	   l5 = new JLabel(new ImageIcon(getClass().getResource("image/pass2.gif")));
	  
	   l5.setBounds(-5,0,400,460);
	   P1.add(l5);




       this.add(P1);
	   this.add(P2);
       setVisible(true);




            b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Login frame = new Login();
                frame.setVisible(true);
            }
			});
			
            
			 b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Login frame = new Login();
                frame.setVisible(true);
            }
			 });
			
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

		
			
	
}
	
	public static void main(String [] args)
	{
		ForgotPass r = new ForgotPass();
		r.setVisible(true);
	}
	  
}