package calculator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Bhandling implements ActionListener{
	String op="";
	double z=0,y=0,lastans=0;
	Frame obj; //object to access atribut in frame class
	public Bhandling(Frame f1){
		obj=f1;
		//add listener
		obj.equal.addActionListener(this);
		obj.mod.addActionListener(this);
		obj.dot.addActionListener(this);
		obj.reverse.addActionListener(this);
		obj.delete.addActionListener(this);
		obj.div.addActionListener(this);
		obj.mul.addActionListener(this);
		obj.plus.addActionListener(this);
		obj.menis.addActionListener(this);
		obj.b0.addActionListener(this);
		obj.b1.addActionListener(this);
		obj.b2.addActionListener(this);
		obj.b3.addActionListener(this);
		obj.b4.addActionListener(this);
		obj.b5.addActionListener(this);
		obj.b6.addActionListener(this);
		obj.b7.addActionListener(this);
		obj.b8.addActionListener(this);
		obj.b9.addActionListener(this);
        obj.ans.addActionListener(this);
	}
	@Override
	 public void actionPerformed(ActionEvent e) {
		// numbers
		if(e.getSource()==obj.b0) {obj.t.setText(obj.t.getText()+"0");}
		else if(e.getSource()==obj.b1) {obj.t.setText(obj.t.getText()+"1");}
		else if(e.getSource()==obj.b2) {obj.t.setText(obj.t.getText()+"2");}
		else if(e.getSource()==obj.b3) {obj.t.setText(obj.t.getText()+"3");}
		else if(e.getSource()==obj.b4) {obj.t.setText(obj.t.getText()+"4");}
		else if(e.getSource()==obj.b5) {obj.t.setText(obj.t.getText()+"5");}
		else if(e.getSource()==obj.b6) {obj.t.setText(obj.t.getText()+"6");}
		else if(e.getSource()==obj.b7) {obj.t.setText(obj.t.getText()+"7");}
		else if(e.getSource()==obj.b8) {obj.t.setText(obj.t.getText()+"8");}
		else if(e.getSource()==obj.b9) {obj.t.setText(obj.t.getText()+"9");}
		else if(e.getSource()==obj.ans) {obj.t.setText(String.valueOf(lastans));}
		//dot
		else if(e.getSource()==obj.dot) {
			if(!obj.t.getText().contains("."))
				obj.t.setText(obj.t.getText()+".");}
		//clear
		else if (e.getSource() == this.obj.delete) {
			obj.t.setText("");
			z = 0;
			y =  0;
			op="";
         obj.l.setText("");}
		
		 if(e.getSource()==obj.reverse) {
			String text = obj.t.getText();
			if(!text.isEmpty()){
				obj.t.setText(text.substring(0, text.length() - 1));}
		}
		// operations
		else if(e.getSource()==obj.mod) {z=Double.parseDouble(obj.t.getText());
		obj.t.setText("");
		op="%";
	    obj.l.setText(op);}
		else if(e.getSource()==obj.plus) {z=Double.parseDouble(obj.t.getText());
		obj.t.setText("");
		op="+";
		obj.l.setText(op);}
		else if(e.getSource()==obj.menis) {z=Double.parseDouble(obj.t.getText());
		obj.t.setText("");
		op="-";
	    obj.l.setText(op);}
		else if(e.getSource()==obj.mul) {z=Double.parseDouble(obj.t.getText());
		obj.t.setText("");
		op="*";
	    obj.l.setText("x");}
		else if(e.getSource()==obj.div) {	z=Double.parseDouble(obj.t.getText());
		obj.t.setText("");
		op="/";
	    obj.l.setText(op);}
		// equal button
else if(e.getSource()==obj.equal) {
	obj.l.setText(""); // clear the label
	if(op.equals("+")) {y=Double.parseDouble(obj.t.getText());
        lastans=z+y;
        obj.t.setText(z+" + "+y+" = " +(y+z));}
	else if(op.equals("-")) {y=Double.parseDouble(obj.t.getText());
         lastans=z-y;
        obj.t.setText(z+" - "+y+" = " +(z-y));}
	else if(op.equals("*")) {y=Double.parseDouble(obj.t.getText());
         lastans=z*y;
        obj.t.setText(z+" x "+y+" = " +(z*y));}
	else if(op.equals("/")) {y=Double.parseDouble(obj.t.getText());
         lastans=z/y;
        obj.t.setText(z+" /"+y+" = " +(z/y));}
else if(op.equals("%")){
     lastans=z/100;
    obj.t.setText(z+" % "+" = " +(z/100));}
}
}
}