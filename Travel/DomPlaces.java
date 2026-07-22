
import java.lang.* ;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
 
public class DomPlaces extends JFrame {

 
    private Container c;
   
    private JLabel label1, imgLabel;
    private Font f1, f2, f3;
    private ImageIcon logo;
    private JButton btn1, btn2, btn3, nBtn;
    private Cursor cursor;
    private JRadioButton country1, country2, country3, country4;
    private ButtonGroup jButtonGroup;
    private int country = 0;
 
    DomPlaces() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Domestic Places");
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
 
        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#ECF0F1"));
 
     
 
        // Logo
        logo = new ImageIcon(getClass().getResource("/image/dom1.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0,800,500);
        c.add(imgLabel);
 
        // Fonts
        f1 = new Font("Segoe UI Black", Font.PLAIN, 35);
        f2 = new Font("Segoe UI Semibold", Font.PLAIN, 20);
        f3 = new Font("Segoe UI Black", Font.PLAIN, 25);
 
        // Cursor for JButtons and Radio Buttons
        cursor = new Cursor(Cursor.HAND_CURSOR);
 
    
 
        // Country JButtons
        country1 = new JRadioButton("Cox's Bazar");
        country1.setBounds(60, 330, 150, 50);
        country1.setFont(f2);
        country1.setBackground(Color.decode("#ECF0F1"));
        country1.setCursor(cursor);
        imgLabel.add(country1);
 
        country2 = new JRadioButton("Sylhet");
        country2.setBounds(470, 333, 100, 50);
        country2.setFont(f2);
        country2.setBackground(Color.decode("#ECF0F1"));
        country2.setCursor(cursor);
        imgLabel.add(country2);
 
        country3 = new JRadioButton("Kuakata");
        country3.setBounds(590, 177, 100, 50);
        country3.setFont(f2);
        country3.setBackground(Color.decode("#ECF0F1"));
        country3.setCursor(cursor);
        imgLabel.add(country3);
 
 
        country4 = new JRadioButton("Chittagong");
        country4.setBounds(180, 175, 150, 50);
        country4.setFont(f2);
        country4.setBackground(Color.decode("#ECF0F1"));
        country4.setCursor(cursor);
        imgLabel.add(country4);
 
        // To Group JButtons
        jButtonGroup = new ButtonGroup();
        jButtonGroup.add(country1);
        jButtonGroup.add(country2);
        jButtonGroup.add(country3);
        jButtonGroup.add(country4);
        //jButtonGroup.add(country5);
 
        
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
               PreCosPacks frame = new PreCosPacks();
                frame.setVisible(true);
            }
     
});
	   country1 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              DomCox  frame = new DomCox();
                frame.setVisible(true);
            }
        });
	  
          country2 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              DomSylhet  frame = new DomSylhet();
                frame.setVisible(true);
            }
        });
	   country3 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              Domkuakata  frame = new Domkuakata();
                frame.setVisible(true);
            }
        });
	   
	   country4 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              DomCtg  frame = new DomCtg();
                frame.setVisible(true);
            }
        });
	   
	   
}
    public static void main(String[] args) {
 
        DomPlaces frame = new DomPlaces();
        frame.setVisible(true);
    }
}
 