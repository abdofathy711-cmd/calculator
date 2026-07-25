package calculator;
public class calc1{
	public static void main(String[] args) {
		Frame obj=new Frame();
		Bhandling b=new Bhandling(obj);
		new Khandling(obj,b);
		new menu(obj);
		new Slider(obj);
	}
	}