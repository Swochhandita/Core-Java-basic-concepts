package src.javaswing;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class LoginForm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernametxt;
	private JPasswordField passwordtxt;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginForm frame = new LoginForm();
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
	public LoginForm() {
		setTitle("LoginForm");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 390, 244);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setBounds(33, 68, 89, 26);
		contentPane.add(lblNewLabel);
		
		JLabel unerror = new JLabel("");
		unerror.setForeground(new Color(255, 0, 0));
		unerror.setBounds(146, 27, 173, 14);
		contentPane.add(unerror);
		
		JLabel pswerror = new JLabel("");
		pswerror.setForeground(new Color(255, 0, 0));
		pswerror.setBounds(146, 96, 187, 14);
		contentPane.add(pswerror);
		
		usernametxt = new JTextField();
		usernametxt.addKeyListener(new KeyAdapter() {
			@Override// this method is used to hide the unerror message once the user starts to write in it.
			public void keyTyped(KeyEvent e) {
				if(!unerror.getText().isBlank()) {
					unerror.setText("");
				}
			}
		});
		usernametxt.setBounds(146, 49, 187, 37);
		contentPane.add(usernametxt);
		usernametxt.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(33, 108, 72, 26);
		contentPane.add(lblNewLabel_1);
		
		passwordtxt = new JPasswordField();
		passwordtxt.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				if(!pswerror.getText().isBlank()) {
					pswerror.setText("");
				}
			}
		});
		passwordtxt.setBounds(146, 111, 187, 37);
		contentPane.add(passwordtxt);
		
		
		
		JLabel lblNewLabel_2 = new JLabel("UserLogin");
		lblNewLabel_2.setForeground(new Color(255, 128, 128));
		lblNewLabel_2.setBackground(new Color(255, 255, 128));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(146, 0, 151, 27);
		contentPane.add(lblNewLabel_2);
		
		

		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//JOptionPane.showMessageDialog(null, "Hello");
				//login form validation.
				if(usernametxt.getText().isBlank()) {
					//JOptionPane.showMessageDialog(usernametxt, "username is required");
				unerror.setText("please. enter username!!");
					return;
				}
				if(passwordtxt.getText().isBlank()) {
					//JOptionPane.showMessageDialog(passwordtxt, "Password is required");
					pswerror.setText("please. enter password!!");
					return;
				}
				String un = usernametxt.getText();
				String psw = passwordtxt.getText();
				//String psw= String.valueOf(passwordtxt.getPassword());
				if(un.equals("Ram")&& psw.equals("123")){
					JOptionPane.showMessageDialog(null , "Login Sucessful...");
					new Home().setVisible(true);// new home is direct object of the home.
					dispose();
				}else {
					JOptionPane.showMessageDialog(null , "Login failed...");
				}
				//clear login form
				usernametxt.setText("");//USED TO CLEAR THE PREVIOUS USERNAME AND PASSWORD AUTOMATICALLY.
				passwordtxt.setText("");
				
			}
		});
		btnNewButton.setBackground(new Color(0, 255, 255));
		btnNewButton.setBounds(183, 159, 89, 23);
		contentPane.add(btnNewButton);
	}
}
