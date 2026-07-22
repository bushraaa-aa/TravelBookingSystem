import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.nio.file.*;


public class Login extends JFrame
{

    JLabel l1,l2,l3,l4,l5;
	   
	JTextField t1;
	   
	JButton b1,b2,b3,b4,b5,b6;
	   
	JPasswordField pa1;
	   
	JPanel P1,P2;

	JCheckBox c1;
	

    public Login ()
    {
        super(" log in ");
		this.setSize(750,500);
		setLocationRelativeTo(null);
		setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



  
        P1 = new JPanel();
        P1.setBounds(0,0,380,500);
        P1.setLayout(null);


		P2 = new JPanel();
        P2.setBounds(380,0,380,500);
        P2.setBackground(Color.decode("#dadada"));
        P2.setLayout(null);


    
        l1 = new JLabel("Don't have an account?");
		l1.setFont(new Font("Serif",Font.PLAIN,16));
		l1.setForeground(Color.black);
		l1.setBounds(510,13,150,15);
		P2.add(l1);

        l2 = new JLabel("Hello! Let's get started");
		l2.setFont(new Font("Serif",Font.BOLD,28));
		l2.setForeground(Color.black);
		l2.setBounds(420,80,500,28);
		P2.add(l2);

      
   
        l3 = new JLabel("User Name:");
        l3.setFont(new Font("Serif",Font.PLAIN,25));
        l3.setForeground(Color.black);
        l3.setBounds(400,140,250,20);
        P2.add(l3);
    
        t1 = new JTextField();
		t1.setFont(new Font("Serif",Font.PLAIN,19));
        t1.setBounds(400,170,200,27);
        P2.add(t1);
        


  
       l4 = new JLabel("Password:");
	   l4.setFont(new Font("Serif",Font.PLAIN,25));
	   l4.setForeground(Color.black);
	   l4.setBounds(400,215,250,20);
	   P2.add(l4);
			
	   pa1 = new JPasswordField();
	   pa1.setEchoChar('*');
	   pa1.setFont(new Font("Serif",Font.PLAIN,22));
	   pa1.setBounds(400,245,200,27);
	   P2.add(pa1);



  
	   b1 = new JButton("Sign Up");
	   b1.setFont(new Font("Serif",Font.BOLD,14));
	   b1.setForeground(Color.red);
	   b1.setBackground(new Color(240,240,240));
	   b1.setBorder(null);
	   b1.setBounds(665,9,55,20);
	   b1.setFocusable(false);
	   b1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	   P2.add(b1);
	   
	   

	   b2 = new JButton("Sign in");
	   b2.setFont(new Font("Serif",Font.BOLD,22));
	   b2.setForeground(Color.BLUE);
	   b2.setBounds(450,400,158,35); 
	   b2.setForeground(Color.decode("#318CE7"));
       b2.setOpaque(true);
       P2.add(b2);


        b3 = new JButton();
        b3.setIcon(new ImageIcon("image/return.png"));
        b3.setBounds(10, 400, 35, 35);
        b3.setForeground(Color.white);
        b3.setCursor(new Cursor(Cursor.HAND_CURSOR));
        P1.add(b3);
		
        b4 = new JButton("Forgot Password?");
        b4.setBounds(400, 300, 240, 40);
        b4.setForeground(Color.black);
        b4.setFont(new Font("Serif", Font.BOLD, 18));
        P2.add(b4);


       b5 = new JButton();
       b5.setIcon(new ImageIcon("image/icon2.png"));
       b5.setBounds(615, 245, 25, 20);
       b5.setForeground(Color.white);
       b5.setFont(new Font("Segoe UI", Font.BOLD, 25));
       b5.setCursor(new Cursor(Cursor.HAND_CURSOR));
       b5.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
       b5.setFocusPainted(false);
       b5.setContentAreaFilled(false);
 
        P2.add(b5);
		
		

        b6 = new JButton();
        b6.setIcon(new ImageIcon("image/icon3.png"));
        b6.setBounds(615, 245, 25, 20);
        b6.setForeground(Color.black);
        b6.setFont(new Font("Segoe UI", Font.BOLD, 25));
		b6.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
       b6.setCursor(new Cursor(Cursor.HAND_CURSOR));
	   b6.setFocusPainted(false);
		b6.setContentAreaFilled(false);
        P2.add(b6);




    //image
	   l5 = new JLabel(new ImageIcon(getClass().getResource("image/plane17.gif")));
	  
	   l5.setBounds(-30,0,410,465);
	   P1.add(l5);




       this.add(P1);
	   this.add(P2);
       setVisible(true);




            b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Welcome frame = new Welcome();
                frame.setVisible(true);
            }
			});
			
            b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Registration frame= new Registration();
                frame.setVisible(true);
            }
        });
			 b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
				//UserName
				String TF=t1.getText().toLowerCase();
				//Password
				String TF1=pa1.getText();
				if (TF.isEmpty() || TF1.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
				JOptionPane.WARNING_MESSAGE);
				}
                
				else{
					try{
						String userNameS = "User Name : " + TF;
                        String passwordS = "Password : " + TF1;
                        BufferedReader reader = new BufferedReader(new FileReader(".\\Data\\userdata.txt"));
						int totalLines = 0;
                        while (reader.readLine() != null)
                           totalLines++;
                        reader.close();
						for (int i = 0; i <= totalLines; i++) {
                           String line = Files.readAllLines(Paths.get(".\\Data\\userdata.txt")).get(i);
                            if (line.equals(userNameS)) {
                                String line2 = Files.readAllLines(Paths.get(".\\Data\\userdata.txt")).get((i + 1));
                                if (line2.equals(passwordS)) {
                                    JOptionPane.showMessageDialog(null, "Login Successful.", "Sky Plane!!",
                                            JOptionPane.WARNING_MESSAGE);

                              setVisible(false);
                             Packges frame = new Packges();
                             frame.setVisible(true);
							 break;
                                }
                            }
                        }
						
					}
					 catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Invalid User Name or Password!", "Warning!",
                                JOptionPane.WARNING_MESSAGE);
                    }
				
				}
               
                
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

		
			 b4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                ForgotPass frame = new ForgotPass();
                frame.setVisible(true);
            }
			 });
			
	
}
	
	public static void main(String [] args)
	{
		Login r = new Login();
		r.setVisible(true);
	}
	  
}