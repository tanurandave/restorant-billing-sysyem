package HotelDemo;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminDemo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminDemo frame = new AdminDemo();
					frame.setVisible(true);
					frame.setTitle("Admin Panel");
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public AdminDemo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(00, 00, 939, 737);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		Button button = new Button("previous");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			LoginDemo ld=new LoginDemo();
			ld.setVisible(true);
			ld.setSize(1400, 1200);
			dispose();
			}
		});
		button.setBounds(20, 32, 127, 33);
		contentPane.add(button);
		
		Button button_1 = new Button("DashBoard");
		button_1.setBounds(192, 47, 181, 21);
		contentPane.add(button_1);
		
		Button button_2 = new Button("Current order");
		button_2.setBounds(464, 47, 213, 21);
		contentPane.add(button_2);
		
		Button button_3 = new Button("pending order");
		button_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		button_3.setBounds(708, 47, 206, 21);
		contentPane.add(button_3);
	}
}
