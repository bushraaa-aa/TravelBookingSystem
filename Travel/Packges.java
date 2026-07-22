import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Packges extends JFrame {

    private Container c;
    private ImageIcon icon;
    private JLabel label1,imgLabel;
    private Font f1, f2, f3;
    private ImageIcon logo;
    private JButton btn1, btn3, nBtn;
    private Cursor cursor;
    private JRadioButton precosPacks, myoPacks;
    private ButtonGroup jButtonGroup;
    private int pack = 0;

    Packges() {
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Packages");
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
        this.setResizable(false);

        c = this.getContentPane();
        c.setLayout(null);
        c.setBackground(Color.decode("#FFFFFF"));

        f1 = new Font("Segoe UI Black", Font.BOLD, 14);
        f2 = new Font("Segoe UI Black", Font.BOLD, 35);
        f3 = new Font("Segoe UI Black", Font.PLAIN, 25);

        
        cursor = new Cursor(Cursor.HAND_CURSOR);
        logo = new ImageIcon(getClass().getResource("/image/plane22.gif"));
       imgLabel = new JLabel(logo);
        imgLabel.setBounds(0, 0, 800, 500);
       c.add(imgLabel);
	  
	

        precosPacks = new JRadioButton("Create Packages");
        precosPacks.setBounds(300, 210, 160, 30);
        precosPacks.setFont(f1);
        precosPacks.setCursor(cursor);
	    precosPacks.setForeground(Color.white);
		precosPacks.setBackground(Color.BLACK);
        imgLabel.add(precosPacks);

        myoPacks = new JRadioButton("Create Own Packages");
        myoPacks.setBounds(290, 260, 190, 30);
        myoPacks.setFont(f1);
        myoPacks.setCursor(cursor);
		myoPacks.setForeground(Color.white);
		myoPacks.setBackground(Color.BLACK);
      
        imgLabel.add(myoPacks);

        
        cursor = new Cursor(Cursor.HAND_CURSOR);
        jButtonGroup = new ButtonGroup();
        jButtonGroup.add(precosPacks);
        jButtonGroup.add(myoPacks);


        btn1 = new JButton();
        btn1.setIcon(new ImageIcon("image/return.png"));
        btn1.setBounds(10, 365, 35, 35);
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
              Login  r = new Login ();
                r.setVisible(true);
            }
		
			});
          myoPacks.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
            myo  r = new myo();
                r.setVisible(true);
            }
		
			});


           precosPacks  .addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                setVisible(false);
             PreCosPacks  r = new PreCosPacks ();
                r.setVisible(true);
            }
		
			});





	}

    public static void main(String[] args) {

        Packges frame = new Packges();
        frame.setVisible(true);
    }
}