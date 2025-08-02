package HotelDemo;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class HelpDemo extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HelpDemo frame = new HelpDemo();
					frame.setVisible(true);
					frame.setSize(1400,1200);
					frame.setTitle(" order!!!");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public HelpDemo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(00, 00, 910, 614);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 96));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
	/*	BackgroundPanel3 contentPane = new BackgroundPanel3("C:\\Users\\randa\\eclipse-workspace\\Micro\\src\\oopj_project\\r1.jfif");
        contentPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
		
        
		*/ Button button = new Button(">>");
		button.setForeground(new Color(128, 0, 255));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				HomeDemo hm=new HomeDemo();
				hm.setVisible(true);
				hm.setSize(1400,1200);
				dispose();
			
			}
		});
		button.setBounds(10, 10, 70, 21);
		contentPane.add(button);
		Label textField_2 = new Label();
		textField_2.setBounds(743, 301, 143, 36);
		contentPane.add(textField_2);

		
		Label label = new Label("Email :");
		label.setFont(new Font("Dialog", Font.ITALIC, 11));
		label.setBounds(460, 128, 77, 21);
		contentPane.add(label);
		
		Label label_1 = new Label("Mobile No :");
		label_1.setFont(new Font("Dialog", Font.ITALIC, 11));
		label_1.setBounds(427, 169, 110, 36);
		contentPane.add(label_1);
		
		TextField textField = new TextField();
		textField.setBounds(637, 128, 100, 21);
		contentPane.add(textField);
		
		TextField textField_1 = new TextField();
		textField_1.setBounds(637, 184, 100, 21);
		contentPane.add(textField_1);
		
		 Button button_1 = new Button("Submit");
	        button_1.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                String email = textField.getText();
	                String mobile = textField_1.getText();
	                HelpDemo frame = new HelpDemo();
	                if (isValidEmail(email) && !mobile.isEmpty()) {
	                    JOptionPane.showMessageDialog(frame,"Successful..!!!");
	                    textField.setText("");
	                    textField_1.setText("");
	                } else {
	                	 JOptionPane.showMessageDialog(frame," faild try again");
		                    
	                }
	            }
	        });
	        button_1.setBounds(556, 278, 100, 36);
	        contentPane.add(button_1);
	        Button button_2 = new Button("Contact");
	        button_2.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                ContactPage cp = new ContactPage();
	              cp.setVisible(true);
	              cp.setSize(1400,1200);
	               dispose();
	            }
	        });
	        button_2.setForeground(new Color(255, 0, 255));
	        button_2.setBounds(10, 49, 134, 29);
	        contentPane.add(button_2);
	        
	        JLabel lblNewLabel = new JLabel("Help");
	        lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 25));
	        lblNewLabel.setBounds(571, 57, 100, 29);
	        contentPane.add(lblNewLabel);
	    }
	    
	    // Method to validate email address
	    private boolean isValidEmail(String email) {
	        // Regular expression for email validation
	        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
	        return email.matches(emailRegex);
	    }
	}

/*
class BackgroundPanel3 extends JPanel {
  
	private static final long serialVersionUID = 1L;
	private Image backgroundImage;

    public BackgroundPanel3(String imagePath) {
        try {
            backgroundImage = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
    } 
} 
*/


