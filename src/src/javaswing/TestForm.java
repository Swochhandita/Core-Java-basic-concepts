package src.javaswing;

import javax.swing.JButton;
import javax.swing.JFrame;

public class TestForm {
public static void main(String[] args) {
	JFrame form= new JFrame();
	form.setSize(800,500);
	form.setTitle("Test Form");
	form.setLayout(null);//also called absolute layout
	//create JButton
	JButton jb= new JButton("Hello");
//	jb.setSize(200,40);
	jb.setBounds(100, 50, 200, 40);
	form.add(jb);
	
	form.setVisible(true);// to show the form.
}
}
