package HotelDemo;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

public class OrderPageDemo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					OrderPageDemo frame = new OrderPageDemo();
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
	public OrderPageDemo() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(00, 00, 1327, 1107);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 96));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		BackgroundPaneld contentPane = new BackgroundPaneld("C:\\Users\\randa\\eclipse-workspace\\Micro\\src\\oopj_project\\r3.jfif");
        contentPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
		
		Button button = new Button("Previous");
		button.setForeground(new Color(128, 0, 255));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				HomeDemo hm=new HomeDemo();
				hm.setVisible(true);
				hm.setSize(1400,1200);
				dispose();
			
			}
		});

		button.setBounds(0, 25, 131, 21);
		contentPane.add(button);
		
		JLabel label = new JLabel("");
		label.setBounds(819, 179, 101, 14);
		contentPane.add(label);
		

		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBounds(819, 233, 101, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setBounds(819, 291, 101, 14);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setBounds(819, 353, 101, 21);
		contentPane.add(lblNewLabel_3);
		
		Checkbox checkbox = new Checkbox("Special Tea");
		checkbox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				 if (checkbox.getState()) {
					  label.setText("200 rs");
			        }
				  else {
					  label.setText("");
				  }
			}
		});
		checkbox.setBounds(633, 162, 119, 31);
		contentPane.add(checkbox);
		
		Checkbox checkbox_1 = new Checkbox("Special Biryani");
		checkbox_1.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				 if (checkbox_1.getState()) {
					  lblNewLabel_1.setText("1000 rs");
			        }
				  else {
					  lblNewLabel_1.setText("");
				  }			}
		});
		checkbox_1.setBounds(632, 212, 131, 31);
		contentPane.add(checkbox_1);
		
		Checkbox checkbox_2 = new Checkbox("Special Cake");
		checkbox_2.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				  if (checkbox_2.getState()) {
					  lblNewLabel_2.setText("2000 rs");
			        }
				  else {
					  lblNewLabel_2.setText("");
				  }
				
			}
		});
		checkbox_2.setBounds(632, 278, 131, 21);
		contentPane.add(checkbox_2);
		
		Checkbox checkbox_3 = new Checkbox("Special Veg Thali");
		checkbox_3.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				
				 if (checkbox_3.getState()) {
					  lblNewLabel_3.setText("1000 rs");
			        }
				  else {
					  lblNewLabel_3.setText("");
				  }
			}
		});
		checkbox_3.setBounds(628, 336, 151, 31);
		contentPane.add(checkbox_3);
		
		JButton btnNewButton = new JButton("Order");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				OrderPageDemo frame = new OrderPageDemo();
				int total = 0;
		        StringBuilder res = new StringBuilder();
		        res.append("Selected items:");
		        if (checkbox.getState()) {
		            res.append("\nSpecial Tea 200rs");
		            total += 200;
		        }
		        if (checkbox_1.getState()) {
		            res.append("\nSpecial Biryani 1000rs");
		            total += 1000;
		        }
		        if (checkbox_2.getState()) {
		            res.append("\nSpecial Cake 2000rs");
		            total += 2000;
		        }
		        if (checkbox_3.getState()) {
		            res.append("\nSpecial Veg Thali 1000rs");
		            total += 1000;
		        }
		        if(checkbox_1.getState()!=isSelected()||checkbox_2.getState()!=isSelected()||checkbox_3.getState()!=isSelected()) {
		        	JOptionPane.showMessageDialog(frame,"order Successful..!!"+"\n Your bill is:"+"\nTotal:" + total + "Rs");
			           
		        }
		        else {
		        JOptionPane.showMessageDialog(frame,"you have not order anything ..");
			    
		        }
		        
			}

			private boolean isSelected() {
				// TODO Auto-generated method stub
				return false;
			}
    
				  
			
		});
		btnNewButton.setBounds(635, 425, 89, 23);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("Special Order");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 25));
		lblNewLabel.setBounds(628, 78, 199, 37);
		contentPane.add(lblNewLabel);
	
		
		}
}

class BackgroundPaneld extends JPanel {
   
	private static final long serialVersionUID = 1L;
	private Image backgroundImage;

    public BackgroundPaneld(String imagePath) {
        try {
            backgroundImage = ImageIO.read(new File(imagePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }//  

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
    }
}


