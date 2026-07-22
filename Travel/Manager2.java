import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Manager2 extends JFrame 
{

    private Container c;
    private ImageIcon logo, welcome;
    private JLabel imgLabel;
    private Font f1;
    private JButton btn2,b1,b2,b3,b4,b5, nBtn;
    private Cursor cursor;

    Manager2 () {
        // Frame Layout
        this.setTitle("	Member");
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#F2F2F2"));

       
        // Logo and Images
        logo = new ImageIcon(getClass().getResource("/image/Manager.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);
        
        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 18);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // JButtons
        
        btn2 = new JButton();
        btn2.setIcon(new ImageIcon("image/return.png"));
        btn2.setBounds(10, 400, 35, 35);
        btn2.setForeground(Color.white);
        btn2.setCursor(new Cursor(Cursor.HAND_CURSOR));
         imgLabel.add(btn2);
		 
		
		  b1 = new JButton("Admin");
	   b1.setFont(new Font("Serif",Font.BOLD,15));
	   b1.setForeground(Color.BLUE);
	   b1.setBounds(155,160,90,30); 
	   b1.setForeground(Color.black);
       b1.setOpaque(true);
       imgLabel.add(b1);

       b2 = new JButton("Payment");
	   b2.setFont(new Font("Serif",Font.BOLD,15));
	   b2.setForeground(Color.BLUE);
	   b2.setBounds(610,170,100,30); 
	   b2.setForeground(Color.black);
       b2.setOpaque(true);
       imgLabel.add(b2);


       b3 = new JButton("Choose Destination");
	   b3.setFont(new Font("Serif",Font.BOLD,10));
	   b3.setForeground(Color.BLUE);
	   b3.setBounds(510,350,120,30); 
	   b3.setForeground(Color.black);
       b3.setOpaque(true);
       imgLabel.add(b3);
	   
	   
       b4 = new JButton("Create Package");
	   b4.setFont(new Font("Serif",Font.BOLD,10));
	   b4.setForeground(Color.BLUE);
	   b4.setBounds(230,350,110,30); 
	   b4.setForeground(Color.black);
       b4.setOpaque(true);
       imgLabel.add(b4);
	   
	   
	   
       b5 = new JButton("User Data");
	   b5.setFont(new Font("Serif",Font.BOLD,15));
	   b5.setForeground(Color.BLUE);
	   b5.setBounds(378,170,100,30); 
	   b5.setForeground(Color.black);
       b5.setOpaque(true);
       imgLabel.add(b5);
	   
	   
	   
	   
	   
	   
		 
		 
		 
         btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                setVisible(false);
                Manager frame = new Manager();
                frame.setVisible(true);
            }
        });

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        imgLabel.add(nBtn);

        // Action Listener for JButtons
        // OK Button
       
	    b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                 Admin r = new  Admin ();
                r.setVisible(true);
            }
		
			});
	 b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                  PaymentMethod r = new    PaymentMethod ();
                r.setVisible(true);
            }
		
			});
	 
	 b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                   PreCosPacks r = new   PreCosPacks  ();
                r.setVisible(true);
            }
		
			});
	   
	  
	 b4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                Packges r = new    Packges ();
                r.setVisible(true);
            }
		
			});
	 
	 b5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                   UserData r = new   UserData  ();
                r.setVisible(true);
            }
		
			});
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
    }

    public static void main(String[] args) {

        Manager2 frame = new Manager2();
        frame.setVisible(true);
    }
}
