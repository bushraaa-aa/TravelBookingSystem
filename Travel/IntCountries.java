import java.lang.* ;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
 
public class IntCountries extends JFrame {
 
    private Container c;
   
    private JLabel label1, imgLabel;
    private Font f1, f2, f3;
    private ImageIcon logo;
    private JButton btn1, btn2, btn3, nBtn;
    private Cursor cursor;
    private JRadioButton country1, country2, country3, country4,country5,country6;
    private ButtonGroup jButtonGroup;
    private int country = 0;
 
    IntCountries() {
        // Frame Layout
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("International Countries");
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
 
        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#ECF0F1"));
 
     
 
        // Logo
        logo = new ImageIcon(getClass().getResource("/image/int3.png"));
        imgLabel = new JLabel(logo);
        imgLabel.setBounds(0,0,800,470);
        c.add(imgLabel);
 
        // Fonts
        f1 = new Font("Segoe UI Black", Font.PLAIN, 35);
        f2 = new Font("Segoe UI Semibold", Font.PLAIN, 20);
        f3 = new Font("Segoe UI Black", Font.PLAIN, 25);
 
        // Cursor for JButtons and Radio Buttons
        cursor = new Cursor(Cursor.HAND_CURSOR);
 
        // Title
       
 
        // Country JButtons
        
 
         country1 = new JRadioButton("France");
        country1.setBounds(290, 410, 80, 30);
        country1.setFont(new Font("Serif",Font.BOLD,16));
        country1.setForeground(Color.decode("#318CE7"));
	    country1.setOpaque(true);
        imgLabel.add(country1);
		
 
 
 
         country2 = new JRadioButton("Maldives");
        country2.setBounds(535, 410, 100, 30);
        country2.setFont(new Font("Serif",Font.BOLD,16));
        country2.setForeground(Color.decode("#318CE7"));
	    country2.setOpaque(true);
        imgLabel.add(country2);
		
		
		country3 = new JRadioButton("Greece");
        country3.setBounds(55, 410, 90, 30);
        country3.setFont(new Font("Serif",Font.BOLD,16));
        country3.setForeground(Color.decode("#318CE7"));
	    country3.setOpaque(true);
        imgLabel.add(country3);
		
		
 
    	country4 = new JRadioButton("India");
        
        country4.setBounds(672, 295, 70, 30);
        country4.setFont(new Font("Serif",Font.BOLD,16));
        country4.setForeground(Color.decode("#318CE7"));
	    country4.setOpaque(true);
        imgLabel.add(country4);
		
		
		country5 = new JRadioButton("Nepal");
        country5.setBounds(430, 295,70, 30);
        country5.setFont(new Font("Serif",Font.BOLD,16));
        country5.setForeground(Color.decode("#318CE7"));
	    country5.setOpaque(true);
        imgLabel.add(country5);
		
		
		country6 = new JRadioButton("Switzerland");
        country6.setBounds(145, 295, 115, 30);
        country6.setFont(new Font("Serif",Font.BOLD,16));
        country6.setForeground(Color.decode("#318CE7"));
	    country6.setOpaque(true);
        imgLabel.add(country6);
		
		
		
 
        // To Group JButtons
        jButtonGroup = new ButtonGroup();
        jButtonGroup.add(country1);
        jButtonGroup.add(country2);
        jButtonGroup.add(country3);
        jButtonGroup.add(country4);
        jButtonGroup.add(country5);
        jButtonGroup.add(country6);
		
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
              IntFrance  frame = new IntFrance();
                frame.setVisible(true);
            }
        });
 
  
           country2 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              IntMaldives  frame = new IntMaldives();
                frame.setVisible(true);
            }
        });
         country3 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              IntGreece  frame = new IntGreece();
                frame.setVisible(true);
            }
        });
           country4 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              IntIndia  frame = new IntIndia();
                frame.setVisible(true);
            }
        });
            country5 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              IntNepal  frame = new IntNepal();
                frame.setVisible(true);
            }
        });
		 country6 .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
              IntSwt  frame = new IntSwt();
                frame.setVisible(true);
            }
        });
      
}
    public static void main(String[] args) {
 
        IntCountries frame = new IntCountries();
        frame.setVisible(true);
    }
}
 