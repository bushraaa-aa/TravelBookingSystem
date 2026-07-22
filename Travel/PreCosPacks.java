import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;

public class PreCosPacks extends JFrame {

    private Container c;
    private JLabel  imgLabel;
    private Font f1, f2, f3;
    private ImageIcon logo;
    private JButton  btn1, btn2,btn4 ,nBtn;
    private Cursor cursor;
 
    private ButtonGroup radioButtonGroup;
    private int defPack = 0;

    PreCosPacks() {
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("PreCosPacks");
        this.setSize(750, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#C3E0EA"));

       
     

       logo = new ImageIcon(getClass().getResource("/image/plane21.png"));
       imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, 750, 500);
       c.add(imgLabel);
	   

        
        f1 = new Font("Segoe UI Black", Font.PLAIN, 40);
        f2 = new Font("Segoe UI Black", Font.BOLD, 17);
        f3 = new Font("Segoe UI Black", Font.PLAIN, 25);

       
        cursor = new Cursor(Cursor.HAND_CURSOR);

        
        btn2 = new JButton("International");
        btn2.setBounds(315, 190, 150, 30);
        btn2.setFont(f2);
        btn2.setCursor(cursor);
        btn2.setBackground(Color.decode("#F2F2F2"));
        imgLabel.add(btn2);

        
        btn4 = new JButton("Domestic");
        btn4.setBounds(330, 240, 120, 30);
        btn4.setFont(f2);
        btn4.setCursor(cursor);
        btn4.setBackground(Color.decode("#F2F2F2"));
        imgLabel.add(btn4);

       

       
	   
	   
        btn1 = new JButton();
        btn1.setIcon(new ImageIcon("image/return.png"));
        btn1.setBounds(10, 400, 35, 35);
        btn1.setForeground(Color.white);
        btn1.setFont(new Font("Segoe UI", Font.BOLD, 25));
        btn1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        imgLabel.add(btn1);
        
	   
	   
	   
	   

     

      

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        imgLabel.add(nBtn);
		
		
           btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
               Packges frame = new Packges();
                frame.setVisible(true);
            }
     
});
	        btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                IntCountries frame = new IntCountries();
                frame.setVisible(true);
            }
     
});
            btn4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                DomPlaces frame = new DomPlaces();
                frame.setVisible(true);
            }
     
});
}
    public static void main(String[] args) {
    PreCosPacks frame = new PreCosPacks();
        frame.setVisible(true);
    }

}