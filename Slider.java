package calculator;
import java.awt.Font;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
public class Slider implements ChangeListener {
Frame obj; //object to access atribut in frame class
Slider(Frame f1){
	obj=f1;
obj.s.setMajorTickSpacing(5);
obj.s.addChangeListener(this);}
	@Override
	public void stateChanged(ChangeEvent e) {
		int size=obj.s.getValue();
		obj.t.setFont(new Font("Arial", java.awt.Font.PLAIN, size));}
}