package calculator;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
public class Khandling extends KeyAdapter {
    String op = "";
    double z = 0, y = 0;
    Frame obj; //object to access atribut in frame class
    Bhandling b; //object to share lastans value 
    public Khandling(Frame f1,Bhandling b1) {
    	obj = f1;
        b=b1;
        obj.t.addKeyListener(this);
    }
    @Override
    public void keyTyped(KeyEvent e) {
        char c = e.getKeyChar();
        String text = obj.t.getText();

        if (Character.isDigit(c)) {
            // رقم عادي، اسمح بيه
        }
        else if (c == '.' && !text.contains(".")) {
            // اسمح بنقطة واحدة بس لو مفيش نقطة قبل كده
        }
        else {
            e.consume(); // أي حاجة تانية (حروف أو رموز) امنعها
        }
    }
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_DELETE) {
        	obj.t.setText("");
            z = 0;
            y = 0;
            op = "";
            obj.l.setText("");
        }
        //operation handling
        else if (e.getKeyCode() == KeyEvent.VK_ADD || e.isShiftDown() && e.getKeyCode()==KeyEvent.VK_EQUALS ) {z = Double.parseDouble(obj.t.getText());
        obj.t.setText("");
            op = "+";
            obj.l.setText(op);}
        else if (e.getKeyCode() == KeyEvent.VK_MINUS || e.getKeyCode() == KeyEvent.VK_SUBTRACT) { z = Double.parseDouble(obj.t.getText());
        obj.t.setText("");
            op = "-";
            obj.l.setText(op);}
        else if (e.getKeyCode() == KeyEvent.VK_MULTIPLY) {z = Double.parseDouble(obj.t.getText());
        obj.t.setText("");
            op = "*";
            obj.l.setText("x");}
        else if (e.getKeyCode() == KeyEvent.VK_DIVIDE || e.getKeyCode() == KeyEvent.VK_SLASH) {z = Double.parseDouble(obj.t.getText());
        obj.t.setText("");
            op = "/";
            obj.l.setText(op);}
        else if (e.getKeyCode()== KeyEvent.VK_BACK_SLASH){obj.t.setText(String.valueOf(b.lastans));}
        else if(e.isShiftDown() && e.getKeyCode()==KeyEvent.VK_ENTER) {
        	obj.t.setText("");
           op="a";}
        //equal handling
        else if (e.getKeyCode() == KeyEvent.VK_EQUALS || e.getKeyCode() == KeyEvent.VK_ENTER) {
        	obj.l.setText("");
            if (op.equals("+")) {y = Double.parseDouble(obj.t.getText().substring(1));
                b.lastans = z + y;
                obj.t.setText(z+" + "+y+" = "+ b.lastans);} 
            else if (op.equals("-")) { y = Double.parseDouble(obj.t.getText().substring(1));
                b.lastans = z - y;
                obj.t.setText(z+" - "+y+" = "+ b.lastans);}
            else if (op.equals("*")) {y = Double.parseDouble(obj.t.getText().substring(1));
                b.lastans = z * y;
                obj.t.setText(z+" x "+y+ " = " + b.lastans);} 
            else if (op.equals("/")) {y = Double.parseDouble(obj.t.getText().substring(1));
                b.lastans = z / y;
                obj.t.setText(z+" / "+y+" = "+ (z/y));} 
            else if (op.equals("%")) {
                b.lastans = z /100;
                obj.t.setText(z + " % " +" = " + b.lastans);}
            else if(op.equals("a")) {obj.t.setText("I Love You<3");}//عايزين درجتين بونص
        }
        //percentage handling
        else if (e.isShiftDown() && e.getKeyCode() == KeyEvent.VK_5) {
            if (!obj.t.getText().isEmpty()) {
                z = Double.parseDouble(obj.t.getText());
                obj.t.setText("");
                op = "%";
                obj.l.setText(op);}
        }
    }
}