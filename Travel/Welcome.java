
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Welcome extends JFrame {

    private Container c;
    private ImageIcon icon, logo, welcome;
    private JLabel imgLabel;
    private Font f1;
    private JButton btn1, btn2,btn4,btn5,btn6, nBtn;
    private Cursor cursor;

    Welcome() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Welcome");
        this.setSize(750, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#B2BEB5"));

       

        welcome = new ImageIcon(getClass().getResource("/image/welcome.gif"));
        imgLabel = new JLabel(welcome);
        imgLabel.setBounds(0, 0, welcome.getIconWidth(), welcome.getIconHeight());
        c.add(imgLabel);

        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 15);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

     

         btn1 = new JButton("Exit");
         btn1.setBounds(30,400 , 90, 30);
		 btn1.setFont(f1);

       
	     imgLabel.add(btn1);
	
	
        btn2 = new JButton("Member");
        btn2.setBounds(580, 400, 140, 30);
        btn2.setFont(f1);
      
		
		 btn2.setForeground(Color.decode("#318CE7"));
        btn2.setOpaque(true);
        btn2.setForeground(Color.BLACK);
        imgLabel.add(btn2);
		

      
		
		
		
        btn4 = new JButton("Admin ");
        btn4.setBounds(205, 185, 90, 30);
        btn4.setFont(f1);
      
		
		 btn4.setForeground(Color.decode("#318CE7"));
        btn4.setOpaque(true);
        btn4.setForeground(Color.BLACK);
        imgLabel.add(btn4);
		
        btn5 = new JButton("Passenger ");
        btn5.setBounds(322, 185, 125, 30);
        btn5.setFont(f1);
      
		
		 btn5.setForeground(Color.decode("#318CE7"));
        btn5.setOpaque(true);
        btn5.setForeground(Color.BLACK);
        imgLabel.add(btn5);
		
		
		btn6 = new JButton("Manager ");
        btn6.setBounds(465, 185, 115, 30);
        btn6.setFont(f1);
      
		
		 btn6.setForeground(Color.decode("#318CE7"));
        btn6.setOpaque(true);
        btn6.setForeground(Color.BLACK);
        imgLabel.add(btn6);
		
		
		
		
		
		
		
		
		 
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                System.exit(0);
            }
        });

     
        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                 setVisible(false);
                Member frame = new Member();
                frame.setVisible(true);
            }
        });

		
		btn5.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                 setVisible(false);
                Login frame = new Login();
                frame.setVisible(true);
            }
        });
		
		
		btn4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                 setVisible(false);
                Admin frame = new Admin();
                frame.setVisible(true);
            }
        });
		
	btn6.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                 setVisible(false);
                Manager frame = new Manager();
                frame.setVisible(true);
            }
        });
		
		
	}    
    public static void main(String[] args)
	{

        Welcome frame = new Welcome();
        frame.setVisible(true);
    }
}

