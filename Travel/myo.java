import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.lang.*;
import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;

public class myo extends JFrame 


{   Container c;
    JPanel panel;
    JLabel userLabel,label1,label2, passLabel, imgLabel,u1,u2,u3,u4,u5,u6,u7;
    JTextField userField, p2,tf1,tf2,tf3,tf4,tf5,tf6,tf7,tf8;
	
    JButton regButton, backButton,b1,b2;
	JRadioButton Box1, Box2 ;
    ImageIcon img;
	 JComboBox cb1, cb2,cb3,cb4,cb5;
     ButtonGroup bg;
    Color myColor2;
	JPasswordField pal;
	

  public myo ()
  {
    super("Make My Own Package");
    this.setSize(800, 500);
	setLocationRelativeTo(null);
	 this.setResizable(false);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	 c=this.getContentPane();

    panel = new JPanel(null);
    panel.setBackground(Color.decode("#C3E0EA"));
	c.add(panel);
	
	
	    label1 = new JLabel("Book a Flight:");
        label1.setBounds(60, 60, 300, 60);
        label1.setForeground(Color.white);
        label1.setFont(new Font("Default", Font.BOLD, 26));
		   panel.add(label1);
		
		
	
    userLabel = new JLabel("Flying From:");
	userLabel.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    userLabel.setBounds(60, 160, 150, 20);
    userLabel.setForeground(Color.white);
    panel.add(userLabel);

    tf1 = new JTextField();
	tf1.setFont(new Font("Serif",Font.PLAIN,18));
	tf1.setForeground(Color.BLACK);
    tf1.setBounds(60, 190, 150, 30);
    panel.add(tf1);
	
	u1 = new JLabel("Flying To: ");
	u1.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u1.setBounds(240, 160, 150, 20);
    u1.setForeground(Color.white);
    panel.add(u1);
	
	tf2= new JTextField();
	tf2.setFont(new Font("Serif",Font.PLAIN,18));
    tf2.setBounds(240, 190, 150, 30);
    panel.add(tf2);
	
	u2 = new JLabel("Departure Date: ");
	u2.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u2.setBounds(420, 160, 150, 20);
	u2.setForeground(Color.white);
    panel.add(u2);
	
	
	
	tf3 = new JTextField();
	tf3.setFont(new Font("Serif",Font.PLAIN,18));
    tf3.setBounds(420, 190, 150, 30);
    panel.add(tf3);
	
	
	
        u3 = new JLabel("Hotel Type:");
        u3.setBounds(600, 160, 150, 20);
        u3.setForeground(Color.white);
        u3.setFont(new Font("Segoe UI Black",Font.BOLD,16 ));
        panel.add(u3);
		
		
		String[] cb5Str = { "Hotel Type!", "5 Star Hotel", "4 Star Hotel", "3 Star Hotel", "Local Hotel" };
        cb5 = new JComboBox(cb5Str);
        cb5.setBounds(600, 190, 150, 30);
       cb5.setFont(new Font("Serif", Font.PLAIN, 19));
        cb5.setBackground(Color.WHITE);
        panel.add(cb5);


    u4 = new JLabel("Trip Type: ");
	u4.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u4.setBounds(60, 230, 150, 20);
    u4.setForeground(Color.white);
    panel.add(u4);
	
	
        String[] cb1Str = { "Choose tour type...", "International", "Domestic" };
        cb1 = new JComboBox(cb1Str);
        cb1.setBounds(60, 260, 150, 30);
        cb1.setSelectedIndex(0);
        cb1.setFont(new Font("Segoe UI Black",Font.BOLD,12));
        cb1.setBackground(Color.WHITE);
        panel.add(cb1);
	
     u5 = new JLabel("Ticket Class: ");
	u5.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u5.setBounds(240, 230, 150, 20);
    u5.setForeground(Color.white);
    panel.add(u5);
	
	
	String[] cb4Str = { "Ticket Class...", "Business", "Economy","First Class" };
        cb4 = new JComboBox(cb4Str);
        cb4.setBounds(240, 260, 150, 30);
        cb4.setSelectedIndex(0);
        cb4.setFont(new Font("Segoe UI Black",Font.BOLD,12));
        cb4.setBackground(Color.WHITE);
        panel.add(cb4);
	
	
	
	u6 = new JLabel("Adults: ");
	u6.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u6.setBounds(420, 230, 150, 20);
    u6.setForeground(Color.white);
    panel.add(u6);
	
	
	 String[] cb2Str = { "Total Person ...", "1", "2", "3", "4", "5" };
        cb2 = new JComboBox(cb2Str);
        cb2.setBounds(420, 260, 150, 30);
        cb2.setSelectedIndex(0);
		cb2.setFont(new Font("Segoe UI Black",Font.BOLD,12));
        cb2.setBackground(Color.WHITE);
        panel.add(cb2);
	
	
	
	
    u7 = new JLabel("Children: ");
	u7.setFont(new Font("Segoe UI Black",Font.BOLD,16));
    u7.setBounds(600, 230, 150, 20);
    u7.setForeground(Color.white);
    panel.add(u7);
	
	
	String[] cb3Str = { "Children ...", "1", "2", "3" };
        cb3 = new JComboBox(cb3Str);
        cb3.setBounds(600, 260, 150, 30);
        cb3.setSelectedIndex(0);
		cb3.setFont(new Font("Segoe UI Black",Font.BOLD,14));
        cb3.setBackground(Color.WHITE);
        panel.add(cb3);
	
	
	
	

    regButton = new JButton("Payment");
    regButton.setBounds(590, 390, 150, 35); 
    panel.add(regButton);
     regButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                PaymentMethod r = new PaymentMethod();
                r.setVisible(true);
            }
		
			});

        backButton = new JButton();
        backButton.setIcon(new ImageIcon("image/return.png"));
        backButton.setBounds(10, 385, 35, 35);
        backButton.setForeground(Color.white);
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 25));
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(backButton);
     

    img = new ImageIcon(Registration.class.getResource("/image/myo3.gif"));
    imgLabel = new JLabel(img);
   // imgLabel.setBounds(15, 0, 410, 465); 
    imgLabel.setBounds(0, 0, 800, 500); 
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
                Packges r = new Packges();
                r.setVisible(true);
            }
		
			});
			
  }
			public static void main(String[] args) {

        myo frame = new myo();
        frame.setVisible(true);
    }
}