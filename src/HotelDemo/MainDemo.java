package HotelDemo;

import java.awt.Color;

import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

import HotelDemo.BackgroundPaneldemo;

import java.io.File;
import javax.imageio.ImageIO;
import java.io.IOException;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class MainDemo extends JFrame {

	
	private static final long serialVersionUID = 1L;
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainDemo frame = new MainDemo();
					frame.setVisible(true);
					frame.setSize(1400,1200);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MainDemo() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(00, 00, 1327, 1107);

        BackgroundPaneldemo contentPane = new BackgroundPaneldemo("C:\\Users\\randa\\eclipse-workspace\\Micro\\src\\oopj_project\\r4.jpg");
        contentPane.setForeground(new Color(255, 255, 255));
        contentPane.setBackground(new Color(255, 255, 255));
        contentPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        JLabel lblNewLabel = new JLabel("Welcome to Taj Restorant");
        lblNewLabel.setToolTipText("welcome...!!");
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setFont(new Font("Times New Roman", Font.ITALIC, 30));
        lblNewLabel.setBounds(175, 53, 438, 77);
        contentPane.add(lblNewLabel);
        
        JLabel lblNewLabel1 = new JLabel("Aikda yal tar punha punha yal...");
		lblNewLabel1.setForeground(new Color(255, 255, 255));
		lblNewLabel1.setFont(new Font("Times New Roman", Font.ITALIC, 20));
		lblNewLabel1.setBounds(767, 476, 267, 31);
		contentPane.add(lblNewLabel1);
		
		
        Button button = new Button("Next");
        button.setBackground(new Color(128, 64, 64));
        button.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		HomeDemo ld=new HomeDemo();
        		ld.setVisible(true);
        		ld.setSize(1400,1200);
        	}
        });
        button.setFont(new Font("Times New Roman", Font.ITALIC, 30));
        button.setBounds(989, 588, 234, 60);
        button.setForeground(new Color(255, 255, 255));
        button.setForeground(new Color(255, 255, 255));
        contentPane.add(button);
	}
}

class BackgroundPaneldemo extends JPanel {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Image backgroundImage;

    public BackgroundPaneldemo(String imagePath) {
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



