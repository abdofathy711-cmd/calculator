package calculator;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
public class menu implements ActionListener {
	Frame obj ; //object to access atribut in frame class
	JMenu m1,m2;
	JMenuItem mi1,mi2,mi3,mi4,mi5,mi6,mi7,mi8; 
	menu(Frame f){
		obj=f;
		m1=new JMenu("Background");
		m2=new JMenu("text filed");
		mi1=new JMenuItem("red");
		mi2=new JMenuItem("white");
		mi3=new JMenuItem("black");
		mi4=new JMenuItem("blue");
    	mi5=new JMenuItem("red");
		mi6=new JMenuItem("white");
		mi7=new JMenuItem("black");
		mi8=new JMenuItem("blue");
	mi1.addActionListener(this);
	mi2.addActionListener(this);
	mi3.addActionListener(this);
	mi4.addActionListener(this);
	mi5.addActionListener(this);
	mi6.addActionListener(this);
	mi7.addActionListener(this);
	mi8.addActionListener(this);
	//add items to background menu
	m1.add(mi1);
	m1.add(mi2);
	m1.add(mi3);
	m1.add(mi4);
	//add items to text filed menu
	m2.add(mi5);
	m2.add(mi6);
	m2.add(mi7);
	m2.add(mi8);
	//add menus to menu bar
	obj.mb.add(m2);
	obj.mb.add(m1);}
	@Override
	public void actionPerformed(ActionEvent e) {
	    if (e.getSource() == mi1) { obj.p1.setBackground(Color.red); obj.p1.setForeground(Color.black); }
	    else if (e.getSource() == mi2) { obj.p1.setBackground(Color.white); obj.p1.setForeground(Color.black); }
	    else if (e.getSource() == mi3) { obj.p1.setBackground(Color.black); obj.p1.setForeground(Color.white); }
	    else if (e.getSource() == mi4) { obj.p1.setBackground(Color.blue); obj.p1.setForeground(Color.black); }
	    else if (e.getSource() == mi5) { obj.t.setBackground(Color.red); obj.t.setForeground(Color.black); }
	    else if (e.getSource() == mi6) { obj.t.setBackground(Color.white); obj.t.setForeground(Color.black); }
	    else if (e.getSource() == mi7) { obj.t.setBackground(Color.black); obj.t.setForeground(Color.white); }
	    else if (e.getSource() == mi8) { obj.t.setBackground(Color.blue); obj.t.setForeground(Color.black); }
	}}