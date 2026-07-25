package calculator;
import java.awt.BorderLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JTextField;
public class Frame {
	JFrame f1;
	JPanel p1;
	JButton b0,b1,b2,b3,b4,b5,b6,b7,b8,b9,plus,menis,mul,div,reverse,equal,dot,mod,ans,delete;
	JTextField t;
	JLabel l;
	JMenuBar mb;
	JSlider s;
	Frame(){
		f1=new JFrame("calculator");
		f1.setSize(294, 460);
		f1.setResizable(false); // make the size fixed
		f1.setLocationRelativeTo(null); // to appear in the middle of the screen
		f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//program close when the screen closed
		// the icon in the frame 
		ImageIcon img = new ImageIcon("C:\\Users\\abdelrhman\\OneDrive - October 6 University Egypt\\Desktop\\abdelrhman data structures\\calculator\\src\\calculator\\icon.jpg.jpg");
		f1.setIconImage(img.getImage());
		//variables
		p1=new JPanel();
		t=new JTextField();
		l=new JLabel();
		ans=new JButton("Ans");
		b0=new JButton("0");
		b1=new JButton("1");
		b2=new JButton("2");
		b3=new JButton("3");
		b4=new JButton("4");
		b5=new JButton("5");
		b6=new JButton("6");
		b7=new JButton("7");
		b8=new JButton("8");
		b9=new JButton("9");
	menis=new JButton("-");
	plus=new JButton("+");
	mul=new JButton("x");
	div=new JButton("/");
	reverse=new JButton("←");
	delete=new JButton("C");
	dot=new JButton(".");
	mod=new JButton("%");
	equal=new JButton("=");
	mb=new JMenuBar();
	s=new JSlider(10,30,20);
	// set layout
	p1.setLayout(null);
	f1.setLayout(new BorderLayout());
	p1.setBounds(0,0,280,390);
	ans.setBounds(250,10,20,20);
	t.setBounds(0,0,280,130);
	l.setBounds(250,42,25,25);
	b0.setBounds(10, 320, 90, 50);
	b1.setBounds(10, 260, 40, 50);
	b2.setBounds(60,260,40,50);
	b3.setBounds(110,260,40,50);
	b4.setBounds(10,200,40,50);
	b5.setBounds(60,200,40,50);
	b6.setBounds(110,200,40,50);
	b7.setBounds(10,140,40,50);
	b8.setBounds(60, 140, 40, 50);
	b9.setBounds(110,140,40,50);
	menis.setBounds(220,200,50,50);
	plus.setBounds(220, 260, 50, 50);
	mul.setBounds(160,260,50,50);
	delete.setBounds(220,140,50,50);
	div.setBounds(160,200,50,50);
	reverse.setBounds(160,140,50,50);
	dot.setBounds(110,320,40,50);
	mod.setBounds(160,320,50,50);
	equal.setBounds(220,320,50,50);
	// text font 
		l.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 20));
		l.setHorizontalAlignment(JTextField.CENTER); // to make the text in the middle of the label
		l.setOpaque(false);// to make label transparent
		ans.setBorderPainted(false);// to make ans botton transparent
	// add components
	p1.add(t);
	t.add(ans);
	t.add(l);
	p1.add(reverse);
	p1.add(equal);
	p1.add(mod);
	p1.add(dot);
	p1.add(div);
	p1.add(mul);
	p1.add(delete);
	p1.add(plus);
	p1.add(menis);
		p1.add(b0);
		p1.add(b1);
		p1.add(b2);
		p1.add(b3);
		p1.add(b4);
		p1.add(b5);
		p1.add(b6);
		p1.add(b7);
		p1.add(b8);
		p1.add(b9);
		f1.add(s,BorderLayout.SOUTH);
		f1.setJMenuBar(mb);
	f1.add(p1);
	f1.setVisible(true);	
	}
}