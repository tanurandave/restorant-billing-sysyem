package HotelDemo;

import java.awt.EventQueue;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Label;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.ScrollPane;
import java.awt.List;
import javax.swing.JList;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class ContactPage extends JFrame {

	// private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ContactPage frame = new ContactPage();
					frame.setVisible(true);
					frame.setSize(1400, 1200);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public ContactPage() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(00, 00, 905, 877);
		contentPane = new JPanel();
		contentPane.setToolTipText("");
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		 BackgroundPanel contentPane = new BackgroundPanel("C:\\Users\\randa\\eclipse-workspace\\Micro\\src\\oopj_project\\tr.jpeg");
        contentPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
		 Label label = new Label("Contact_Details ");
		label.setFont(new Font("Dialog", Font.BOLD | Font.ITALIC, 15));
		label.setForeground(new Color(148, 0, 211));
		label.setBounds(663, 71, 218, 29);
		contentPane.add(label);
		
		Label label_1 = new Label("Email :");
		label_1.setFont(new Font("Dialog", Font.ITALIC, 12));
		label_1.setForeground(new Color(0, 0, 255));
		label_1.setBounds(505, 200, 72, 29);
		contentPane.add(label_1);
		
		Label label_2 = new Label("sanskrutipmaindarkar@coep.sveri.ac.in");
		label_2.setBounds(639, 208, 313, 21);
		contentPane.add(label_2);
		
		Label label_3 = new Label("dshravani2011@gamil.com");
		label_3.setBounds(639, 261, 313, 21);
		contentPane.add(label_3);
		
		Label label_4 = new Label("randavetanuja@gmail.com");
		label_4.setBounds(639, 300, 313, 29);
		contentPane.add(label_4);
		
		Label label_5 = new Label("Mobile No :");
		label_5.setForeground(new Color(0, 0, 255));
		label_5.setFont(new Font("Dialog", Font.ITALIC, 12));
		label_5.setBounds(493, 392, 120, 21);
		contentPane.add(label_5);
		
		Label label_6 = new Label("9022690165");
		label_6.setBounds(639, 392, 145, 21);
		contentPane.add(label_6);
		
		Label label_7 = new Label("9579448550");
		label_7.setBounds(639, 442, 127, 21);
		contentPane.add(label_7);
		
		Label label_8 = new Label("9067009229");
		label_8.setBounds(639, 484, 127, 21);
		contentPane.add(label_8);
		
		Button button = new Button(">>");
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HelpDemo hm=new HelpDemo();
				hm.setVisible(true);
				hm.setSize(1400, 1200);
				dispose();
				
			
			}
		});
		button.setBounds(10, 58, 72, 29);
		contentPane.add(button);
	}
}


class BackgroundPanel extends JPanel {
    
	private static final long serialVersionUID = 1L;
	private Image backgroundImage;

    public BackgroundPanel(String imagePath) {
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


