import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Member extends JFrame 
{

    private Container c;
    private ImageIcon logo, welcome;
    private JLabel imgLabel;
    private Font f1;
    private JButton btn1, btn2, nBtn;
    private Cursor cursor;

    Member () {
        // Frame Layout
        this.setTitle("	Member");
        this.setSize(600, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#F2F2F2"));

       
        // Logo and Images
        logo = new ImageIcon(getClass().getResource("/image/member.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, logo.getIconWidth(), logo.getIconHeight());
        c.add(imgLabel);
        
        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 18);

        // Cursor for JButtons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // JButtons
        btn1 = new JButton("DONE");
        btn1.setBounds(240, 425, 120, 30);
        btn1.setFont(f1);
        btn1.setForeground(Color.decode("#318CE7"));
        imgLabel.add(btn1);

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        imgLabel.add(nBtn);

        // Action Listener for JButtons
        // OK Button
        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
				
				 
                setVisible(false);
                Welcome frame = new Welcome();
                frame.setVisible(true);
                
            }
        });
    }

    public static void main(String[] args) {

        Member frame = new Member();
        frame.setVisible(true);
    }
}
