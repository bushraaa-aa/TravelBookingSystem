import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class DomCox extends JFrame {


    private Container c;
    private ImageIcon icon;
    private JLabel label1, label2, label3, imgLabel;
    private Font f1, f2, f3, f4, f5, f6;
    private ImageIcon logo;
    private JButton btn1, btn2, btn3,b1,b2,b3 ,nBtn;
    private Cursor cursor;
	private ImageIcon img;
    private ButtonGroup radioButtonGroup;
    private JRadioButton pack1, pack2, pack3;
    private int selected = 0;

     DomCox () {
  
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Cox's Bazar");
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
       // c.setBackground(Color.decode("#F2F2F2"));











        
        // Fonts
        f1 = new Font("Segoe UI Black", Font.BOLD, 30);
        f2 = new Font("Segoe UI Black", Font.BOLD, 25);
        f3 = new Font("Segoe UI", Font.PLAIN, 25);
        f4 = new Font("Segoe UI", Font.BOLD, 20);
        f5 = new Font("Segoe UI Black", Font.PLAIN, 25);
		f6 = new Font("Segoe UI Semibold", Font.BOLD, 23);

   


        cursor = new Cursor(Cursor.HAND_CURSOR);
        logo = new ImageIcon(getClass().getResource("/image/cox.png"));
       imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, 800, 500);
       c.add(imgLabel);


        // Cursor for JButtons and Radio Buttons
        cursor = new Cursor(Cursor.HAND_CURSOR);

        // Title
        label1 = new JLabel();
        label1.setText("Packages for Cox's Bazar Tour!");
        label1.setBounds(180, 35, 600, 50);
		label1.setForeground(Color.white);
        label1.setFont(f1);
        imgLabel.add(label1);

        label2 = new JLabel();
        label2.setText("Select the package  : ");
        label2.setBounds(240, 70, 500, 50);
		label2.setForeground(Color.white);
        label2.setFont(f1);
        imgLabel.add(label2);

        // Pack 1 Details
        pack1 = new JRadioButton("Package 1");
        pack1.setBounds(105, 130, 160, 30);
        pack1.setFont(f2);
        pack1.setBackground(Color.decode("#F2F2F2"));
        imgLabel.add(pack1);

        label3 = new JLabel();
        label3.setText(" Cox's Bazar ");
 
        label3.setBounds(110, 165, 520, 50);
        label3.setFont(f2);
		label3.setForeground(Color.white);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" Business Class Seat");
        label3.setBounds(92, 210, 520, 50);
		label3.setForeground(Color.white);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 5 Star Hotel ");
        label3.setBounds(125, 240, 520, 50);
        label3.setFont(f4);
		label3.setForeground(Color.white);
        imgLabel.add(label3);
        
        label3 = new JLabel();
        label3.setText(" 2 Persons");
		label3.setForeground(Color.white);
        label3.setBounds(125, 270, 520, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 2 Days");
		label3.setForeground(Color.white);
        label3.setBounds(125, 300, 520, 50);
        label3.setFont(f4);
        imgLabel.add(label3);


        label3 = new JLabel();
        label3.setText(" Suits");
		label3.setForeground(Color.white);
        label3.setBounds(125, 325, 520, 50);
        label3.setFont(f4);
        imgLabel.add(label3);



        label3 = new JLabel();
        label3.setText(" Cost : 30000tk");
		label3.setForeground(Color.white);
        label3.setBounds(125, 350, 520, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        // Pack 2 Details
        pack2 = new JRadioButton("Package 2");
        pack2.setBounds(322, 130, 160, 30);
        pack2.setFont(f2);
        pack2.setBackground(Color.decode("#F2F2F2"));
        imgLabel.add(pack2);

        label3 = new JLabel();
        label3.setText(" Cox's Bazar");
        label3.setBounds(325, 165, 500, 50);
        label3.setFont(f2);
		label3.setForeground(Color.white);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText("Business Class seat ");
		label3.setForeground(Color.white);
        label3.setBounds(310, 210, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 4 Star Hotel");
		label3.setForeground(Color.white);
        label3.setBounds(345, 240, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3); 

        label3 = new JLabel();
        label3.setText(" 2 Persons");
		label3.setForeground(Color.white);
        label3.setBounds(345, 270, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 3 Days");
		label3.setForeground(Color.white);
        label3.setBounds(345, 300, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);
 
         label3 = new JLabel();
        label3.setText(" Couple");
		label3.setForeground(Color.white);
        label3.setBounds(345, 325, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);
 
        label3 = new JLabel();
        label3.setText(" Cost : 20000tk");
		label3.setForeground(Color.white);
        label3.setBounds(345, 350, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        // Pack 3 Details
        pack3 = new JRadioButton("Package 3");
        pack3.setBounds(531, 130, 160, 30);
        pack3.setFont(f2);
        pack3.setBackground(Color.decode("#F2F2F2"));
        imgLabel.add(pack3);

        label3 = new JLabel();
        label3.setText("Cox's Bazar ");
        label3.setBounds(540, 165, 500, 50);
        label3.setFont(f2);
		label3.setForeground(Color.white);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText("Business  Class Seat ");
        label3.setBounds(515, 210, 500, 50);
        label3.setFont(f4);
		label3.setForeground(Color.white);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 5 Star Hotel ");
        label3.setBounds(540, 240, 500, 50);
		label3.setForeground(Color.white);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 3 Persons");
		label3.setForeground(Color.white);
        label3.setBounds(545, 270, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" 3 Days");
		label3.setForeground(Color.white);
        label3.setBounds(545, 300, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        label3 = new JLabel();
        label3.setText(" Deluxe");
		label3.setForeground(Color.white);
        label3.setBounds(545, 325, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);


        label3 = new JLabel();
        label3.setText(" Cost : 50000tk");
		label3.setForeground(Color.white);
        label3.setBounds(545, 350, 500, 50);
        label3.setFont(f4);
        imgLabel.add(label3);

        // To group the radio buttons.
        radioButtonGroup = new ButtonGroup();
        radioButtonGroup.add(pack1);
        radioButtonGroup.add(pack2);
        radioButtonGroup.add(pack3);

        // JButtons
     


        btn2 = new JButton();
        btn2.setIcon(new ImageIcon("image/return.png"));
        btn2.setBounds(10, 410, 35, 35);
        btn2.setForeground(Color.white);
        btn2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        imgLabel.add(btn2);


       b1 = new JButton("Pay");
	   b1.setFont(new Font("Serif",Font.BOLD,22));
	   b1.setForeground(Color.BLUE);
	   b1.setBounds(120,400,130,30); 
	   b1.setForeground(Color.decode("#318CE7"));
       b1.setOpaque(true);
       imgLabel.add(b1);

       b2 = new JButton("Pay");
	   b2.setFont(new Font("Serif",Font.BOLD,22));
	   b2.setForeground(Color.BLUE);
	   b2.setBounds(330,400,130,30); 
	   b2.setForeground(Color.decode("#318CE7"));
       b2.setOpaque(true);
       imgLabel.add(b2);


       b3 = new JButton("Pay");
	   b3.setFont(new Font("Serif",Font.BOLD,22));
	   b3.setForeground(Color.BLUE);
	   b3.setBounds(555,400,130,30); 
	   b3.setForeground(Color.decode("#318CE7"));
       b3.setOpaque(true);
       imgLabel.add(b3);
	   
	   
	 

        nBtn = new JButton("");
        nBtn.setBounds(0, 0, 0, 0);
        c.add(nBtn);

        Handler handler = new Handler();
        pack1.addActionListener(handler);
        pack2.addActionListener(handler);
        pack3.addActionListener(handler);

     
	 
	 
            btn2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
               DomPlaces r = new  DomPlaces  ();
                r.setVisible(true);
            }
		
			});
	 
	  b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                 PaymentMethod  r = new  PaymentMethod  ();
                r.setVisible(true);
            }
		
			});
	 b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                  PaymentMethod  r = new    PaymentMethod ();
                r.setVisible(true);
            }
		
			});
	 
	 b3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
                   PaymentMethod r = new   PaymentMethod  ();
                r.setVisible(true);
            }
		
			});
	 
	 
	 
	 
	 
     
    }



    class Handler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

            if (e.getSource() == pack1) {
                selected = 1;
            } else if (e.getSource() == pack2) {
                selected = 2;
            } else if (e.getSource() == pack3) {
                selected = 3;
            }
        }
    }

    public static void main(String[] args) {

      DomCox   frame = new DomCox();
        frame.setVisible(true);
    }
}
