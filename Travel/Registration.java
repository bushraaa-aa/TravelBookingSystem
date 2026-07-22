import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;

public class Registration extends JFrame 


{   Container c;
    JPanel panel;
    JLabel userLabel,label1,label2, passLabel, imgLabel,u1,u2,u3;
    JTextField userField, p2,tf1,tf2,tf3,tf4,tf5;
	
    JButton regButton, backButton,b1,b2;
	JRadioButton Box1, Box2 ;
    ImageIcon img;
     ButtonGroup bg;
    Color myColor2;
	JPasswordField pal;
	

  public Registration() 
  {
    super("Registration");
    this.setSize(800, 500);
	setLocationRelativeTo(null);
	 this.setResizable(false);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 c=this.getContentPane();

  //  myColor2 =   P2.setBackground(Color.decode("#C3E0EA"));

    panel = new JPanel(null);
    panel.setBackground(Color.decode("#C3E0EA"));
	c.add(panel);
	
	
	    label1 = new JLabel("Create Account");
        label1.setBounds(460, 0, 300, 60);
        label1.setForeground(Color.black);
        label1.setFont(new Font("Default", Font.BOLD, 30));
		   panel.add(label1);
		
		
	
    userLabel = new JLabel("Full Name:");
	userLabel.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    userLabel.setBounds(420, 50, 200, 20);
    userLabel.setForeground(Color.BLACK);
    panel.add(userLabel);

    tf1 = new JTextField();
	tf1.setFont(new Font("Serif",Font.PLAIN,18));
	tf1.setForeground(Color.BLACK);
    tf1.setBounds(420, 77, 220, 30);
    //userField.addActionListener(this);
    panel.add(tf1);
	
	u1 = new JLabel("Mobile number: ");
	u1.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u1.setBounds(420, 110, 200, 20);
    u1.setForeground(Color.BLACK);
    panel.add(u1);
	
	tf2= new JTextField();
	tf2.setFont(new Font("Serif",Font.PLAIN,18));
    tf2.setBounds(420, 140, 220, 30);
    //userField.addActionListener(this);
    panel.add(tf2);
	
	u2 = new JLabel("Email: ");
	u2.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u2.setBounds(420, 170, 200, 20);
	u2.setForeground(Color.BLACK);
    panel.add(u2);
	
	
	
	tf3 = new JTextField();
	tf3.setFont(new Font("Serif",Font.PLAIN,18));
    tf3.setBounds(420, 200, 220, 30);
    //userField.addActionListener(this);
    panel.add(tf3);
	
	
	 label2 = new JLabel("Gender:");
        label2.setBounds(420, 230, 100, 30);
        label2.setForeground(Color.black);
        label2.setFont(new Font("Segoe UI Black",Font.BOLD,16 ));
panel.add(label2);
        bg = new ButtonGroup();


        Box1 = new JRadioButton("Male");
        Box1.setBounds(510,230, 100, 30 );
        Box1.setForeground(Color.black);
        Box1.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        Box1.setFocusPainted(false);
        Box1.setBorderPainted(false);
        Box1.setContentAreaFilled(false);
	   panel.add(Box1);
         bg.add(Box1);
      


	  
        Box2 = new JRadioButton("Female", true);
        Box2.setForeground(Color.black);
        Box2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        Box2.setBounds(600,230, 100, 30);
        Box2.setFocusPainted(false);
        Box2.setBorderPainted(false);
        Box2.setContentAreaFilled(false);
		  panel.add(Box2);
         bg.add(Box2);
 
 
 
 
	
        u3 = new JLabel("User Name:");
        u3.setBounds(420, 260, 200, 20);
        u3.setForeground(Color.black);
        u3.setFont(new Font("Segoe UI Black",Font.BOLD,16 ));
        panel.add(u3);
		
		
        tf4 = new JTextField();
        tf4.setBounds(420, 290, 220, 30);
        tf4.setForeground(Color.black);
        tf4.setFont(new Font("Serif", Font.PLAIN, 19));
        tf4.setCaretColor(Color.white);
        panel.add(tf4);



    passLabel = new JLabel("Password:");
	passLabel.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    passLabel.setBounds(420, 320, 200, 20);
    passLabel.setForeground(Color.	BLACK);
    panel.add(passLabel);

    pal = new JPasswordField();
	pal.setFont(new Font("Serif",Font.PLAIN,18));
    pal.setBounds(420, 350, 220, 30);
    panel.add(pal);
	
	

    regButton = new JButton("Submit");
    regButton.setBounds(590, 390, 150, 35); 
    panel.add(regButton);


        backButton = new JButton();
        backButton.setIcon(new ImageIcon("image/return.png"));
        backButton.setBounds(10, 385, 35, 35);
        backButton.setForeground(Color.white);
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(backButton);
     

    img = new ImageIcon(Registration.class.getResource("/image/reg.gif"));
    imgLabel = new JLabel(img);
   // imgLabel.setBounds(15, 0, 410, 465); 
    imgLabel.setBounds(0, 0, 410, 465); 
    panel.add(imgLabel);

    this.add(panel);
	 

      b1 = new JButton();
        b1.setIcon(new ImageIcon("image/icon2.png"));
        b1.setBounds(653, 350, 25, 20);
        b1.setForeground(Color.white);
        b1.setFont(new Font("Segoe UI", Font.BOLD, 25));
        b1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b1.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        b1.setFocusPainted(false);
        b1.setContentAreaFilled(false);
        panel.add(b1);
		
		

        b2 = new JButton();
        b2.setIcon(new ImageIcon("image/icon3.png"));
        b2.setBounds(653, 350, 25, 20);
        b2.setForeground(Color.black);
        b2.setFont(new Font("Segoe UI", Font.BOLD, 25));
		b2.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        b2.setCursor(new Cursor(Cursor.HAND_CURSOR));
	    b2.setFocusPainted(false);
		b2.setContentAreaFilled(false);
        panel.add(b2);



            backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Login r = new Login();
                r.setVisible(true);
            }
		
			});
		
		
			 b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b1) {
                    if (pal.getEchoChar() != '\u0000') {
                        pal.setEchoChar('\u0000');
                        b1.setVisible(false);
                        b2.setVisible(true);
                    }
                }
            }
        });

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == b2) {
                    pal.setEchoChar((Character) UIManager.get("PasswordField.echoChar"));
                    pal.setEchoChar((Character) UIManager.get("PasswordField.echoChar"));
                    b2.setVisible(false);
                    b1.setVisible(true);
                } else {
                }
            }
        });
		
		
			        regButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String textField1 = tf4.getText().toLowerCase(); // User Name
                String textField2 = tf3.getText(); // Email
                String textField3 = pal.getText(); // Password
				String textField5 = tf1.getText();//FullName
                
                
                
                int result = 0;

                if (textField5.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    result = Integer.parseInt(pal.getText());
                    if (textField1.isEmpty() || textField2.isEmpty() || textField3.isEmpty() || textField3.isEmpty()
                            || textField5.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                                JOptionPane.WARNING_MESSAGE);
                    }  else {

                        try {
                            File file = new File(".\\Data\\userdata.txt");
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                            FileWriter fw = new FileWriter(file, true);
                            BufferedWriter bw = new BufferedWriter(fw);
                            PrintWriter pw = new PrintWriter(bw);

                            LocalDateTime myDateObj = LocalDateTime.now();
                            DateTimeFormatter myFormatObj = DateTimeFormatter.ofPattern("HH:mm a, dd/MM/yyyy");

                            String timeAndDate = myDateObj.format(myFormatObj);

                            pw.println("User Name : " + textField1);
                            pw.println("Password : " + textField3);
                            pw.println("Email : " + textField2);
                            
                           
                            pw.println("Time & Date : " + timeAndDate);
                            pw.println("===============================================");
                            pw.close();

                        } catch (Exception ex) {
                            System.out.print(ex);
                        }

                        JOptionPane.showMessageDialog(null, "Registration Successfully Completed.",
                                "Registration Complete", JOptionPane.WARNING_MESSAGE);
                      
                setVisible(false);
                Login r = new Login();
                r.setVisible(true);
                }
            }
			}
        });
  }
	 
    
					

  
    
public static void main(String [] args)
	{
		Registration r = new Registration();
		  r.setVisible(true);
	}

}

