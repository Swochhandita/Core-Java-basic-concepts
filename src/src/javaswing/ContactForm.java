package src.javaswing;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class ContactForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fname;
	private JTextField lname;
	private JTextField etxt;
	private JTextField mtxt;
	private JLabel erfname;
	private JLabel erlname;
	private JLabel eremail;
	private JLabel ermessage;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ContactForm frame = new ContactForm();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ContactForm() {
		setTitle("Contact Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 537, 375);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Contact Form");
		lblNewLabel.setForeground(new Color(0, 128, 255));
		lblNewLabel.setBounds(218, 11, 130, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name:");
		lblNewLabel_1.setBounds(34, 50, 51, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("First name");
		lblNewLabel_2.setBounds(106, 131, 75, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("Last name");
		lblNewLabel_3.setBounds(281, 131, 67, 14);
		contentPane.add(lblNewLabel_3);
		
		fname = new JTextField();
		fname.setBounds(64, 89, 142, 31);
		contentPane.add(fname);
		fname.setColumns(10);
		
		lname = new JTextField();
		lname.setBounds(247, 89, 142, 31);
		contentPane.add(lname);
		lname.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Email:");
		lblNewLabel_4.setBounds(20, 204, 49, 14);
		contentPane.add(lblNewLabel_4);
		
		etxt = new JTextField();
		etxt.setBounds(96, 196, 179, 31);
		contentPane.add(etxt);
		etxt.setColumns(10);
		
		JLabel lblNewLabel_5 = new JLabel("Message:");
		lblNewLabel_5.setBounds(20, 271, 65, 14);
		contentPane.add(lblNewLabel_5);
		
		mtxt = new JTextField();
		mtxt.setBounds(97, 264, 178, 29);
		contentPane.add(mtxt);
		mtxt.setColumns(10);
		
		JButton btnNewButton = new JButton("Submit");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String f=fname.getText();
				String l=lname.getText();
				String email=etxt.getText();
				String msg= mtxt.getText();
				if(f.isBlank()) {
					erfname.setText("First name is required!!");
					
				}
				if(l.isBlank()) {
					erlname.setText("Second name is required!!");
					
				}
				if(email.isBlank()) {
					eremail.setText("Email is required!!");
					
				}
				if(msg.isBlank()) {
					ermessage.setText("Message is required!!");
					
				}
				
				if(!f.isEmpty()&& !l.isEmpty()&& !email.isEmpty()&& !msg.isEmpty()){
					JOptionPane.showMessageDialog(null,"Contact form submitted...");
					new DashboardContact().setVisible(true);
					dispose();
				}else {
					JOptionPane.showMessageDialog(null,"Please fill all fields.");
				}
				
				
			}
		});
		btnNewButton.setBackground(new Color(192, 192, 192));
		btnNewButton.setBounds(393, 304, 89, 23);
		contentPane.add(btnNewButton);
		contentPane.add(getErfname());
		contentPane.add(getErlname());
		contentPane.add(getEremail());
		contentPane.add(getErmessage());

	}
	private JLabel getErfname() {
		if (erfname == null) {
			erfname = new JLabel("");
			erfname.setForeground(new Color(255, 0, 0));
			erfname.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					if(!erfname.getText().isBlank()) {
						erfname.setText("");
					}
				}
			});
			erfname.setBounds(70, 64, 136, 14);
		}
		return erfname;
	}
	private JLabel getErlname() {
		if (erlname == null) {
			erlname = new JLabel("");
			erlname.setForeground(new Color(255, 0, 0));
			erlname.addKeyListener(new KeyAdapter() {
				@Override
				public void keyTyped(KeyEvent e) {
					if(!erlname.getText().isBlank()) {
						erlname.setText("");
					}
				}
			});
			erlname.setBounds(247, 64, 183, 14);
		}
		return erlname;
	}
	private JLabel getEremail() {
		if (eremail == null) {
			eremail = new JLabel("");
			eremail.setForeground(new Color(255, 0, 0));
			eremail.setBounds(297, 204, 185, 14);
		}
		return eremail;
	}
	private JLabel getErmessage() {
		if (ermessage == null) {
			ermessage = new JLabel("");
			ermessage.setForeground(new Color(255, 0, 0));
			ermessage.setBounds(300, 271, 130, 14);
		}
		return ermessage;
	}
}
