import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Thankyou extends JFrame {

    private Container c;
    private ImageIcon icon, logo, welcome;
    private JLabel imgLabel;
    private Font f1;
   private JButton btn2, nBtn;
    private Cursor cursor;

    Thankyou() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Thank You");
        this.setSize(800,500 );
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#B2BEB5"));

       

        btn2 = new JButton();
        btn2.setIcon(new ImageIcon("image/return.png"));
        btn2.setBounds(10, 410, 35, 35);
        btn2.setForeground(Color.white);
        btn2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        c.add(btn2);
		
		
        welcome = new ImageIcon(getClass().getResource("/image/thanks.gif"));
        imgLabel = new JLabel(welcome);
        imgLabel.setBounds(0, 0, welcome.getIconWidth(), welcome.getIconHeight());
        c.add(imgLabel);

        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 15);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

     

       
		            btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                 SuccessPayment  r = new  SuccessPayment  ();
                r.setVisible(true);
            }
		
			});
		
		
		
		
		
	}    
    public static void main(String[] args)
	{

        Thankyou frame = new Thankyou();
        frame.setVisible(true);
    }
}

