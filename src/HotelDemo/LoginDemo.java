package HotelDemo;

import java.awt.EventQueue;


import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Button;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginDemo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					LoginDemo frame = new LoginDemo();
					frame.setVisible(true);
					frame.setSize(1400,1200);
					frame.setTitle("Login ");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public LoginDemo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(00, 00, 907, 740);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UserName");
		lblNewLabel.setBounds(458, 179, 180, 40);
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(458, 270, 180, 58);
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 18));
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBounds(682, 189, 96, 20);
		contentPane.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(682, 289, 96, 20);
		contentPane.add(textField_1);
		textField_1.setColumns(10);
		
		Button button = new Button("Login");
		button.setBounds(544, 408, 113, 21);
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				 String email = textField.getText();
	                String mobile = textField_1.getText();
	                LoginDemo frame = new LoginDemo();
	                if (isValidEmail(email) && !mobile.isEmpty()) {
	                	   JOptionPane.showMessageDialog(frame,"Successful..!!!");
	 	                  textField.setText("");
	                    textField_1.setText("");
	                } else {
	                	   JOptionPane.showMessageDialog(frame,"Failed try again..!!!");
	 	                  }
	 
			}

			private boolean isValidEmail(String email) {
				String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
		        return email.matches(emailRegex);
			}

			
		});
		contentPane.add(button);
		
		JLabel lblNewLabel_2 = new JLabel("User Login Form");
		lblNewLabel_2.setBounds(525, 68, 283, 58);
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 30));
		contentPane.add(lblNewLabel_2);
		
		Button button_1 = new Button("previous");
		button_1.setBounds(34, 22, 125, 26);
		button_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HomeDemo md=new HomeDemo();
				md.setVisible(true);
				md.setSize(1400,1200);
			
			}
			
		});
		contentPane.add(button_1);
		
		Button button_2 = new Button("Admin");
		button_2.setBounds(34, 84, 133, 21);
		button_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			 AdminLoginDemo ad=new AdminLoginDemo();
			 ad.setVisible(true);
			 ad.setSize(1400,1200);
			 dispose();
			}
		});
		contentPane.add(button_2);
	}
}
