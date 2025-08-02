package HotelDemo;

import javax.swing.JFrame;

import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.List;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JScrollBar;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.awt.event.ActionEvent;
import java.awt.Button;
import java.awt.TextArea;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

public class MenuDemo extends JFrame  implements ItemListener{

	List list, list_1, list_2;
	TextArea textArea;
	public static void main(String[] args) {
		MenuDemo frame = new MenuDemo();

	}

	public MenuDemo() {
		getContentPane().setFont(new Font("Times New Roman", Font.PLAIN, 25));
		getContentPane().setLayout(null);

		BackgroundPaneld7 contentPane = new BackgroundPaneld7(
				"C:\\Users\\randa\\second_year_B29\\DataBaseDemo\\src\\HotelDemo\\mbg1.jpg");
		contentPane.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("Order and Billing");
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 25));
		lblNewLabel.setBounds(525, 49, 364, 51);
		getContentPane().add(lblNewLabel);


		TextArea textArea = new TextArea();
		textArea.setFont(new Font("Times New Roman", Font.PLAIN, 15));
		textArea.setBounds(621, 552, 458, 111);
		getContentPane().add(textArea);

		 list = new List(5, true);
		
		
		
		list.setBounds(63, 177, 228, 349);
		
		
		list.add("mango mess");
		list.add("kulfi");
		list.add("Bebinca");
		list.add("Besan Barfi");
		list.add("Nariyal Ladoo");
		list.add("Badam Katli");
		list.add("Shrikhand");
		list.add("Basundi");
		list.add("Balushahi");
		list.add("Mysore Pak");
		list.add("Peda");
		list.add("Kulfi");
		list.add("Double ka meetha ");
		list.add("Barfi");
		list.add("Kalakand");
		list.add("Halwa");
		list.add("Jalebi");
		list.add("Aamras");
		list.add("Ras Malai");
		list.add("Kheer");
		list.add("Rasgulla");
		list.add("Kaju Barfi");
		getContentPane().add(list);

		String l1[]= {"Ghee Rice","Garlic and Egg Fried Rice","Three Layered Rice","Kashmiri Chicken Pulao","Zafrani Pulao","Brown Basmati Rice Pilaf",
				"Mutton Biryani","Mushroom Risotto ","Scheherazade Biryani","Thai Pineapple Rice Recipe","Basanti Pulao Recipe","Chawal ki Kheer Recipe"};
		int i=0;
		List list_1 = new List(5, true);
		
		for(i=0;i<12;i++)
			list_1.add(l1[i]);
		
		
		list_1.setBounds(403, 177, 246, 349);
		getContentPane().add(list_1);

		 list_2 = new List(5, true);
		list_2.add("Palak paneer");
		list_2.add("Butter Chicken");
		list_2.add("Samosa");
		list_2.add("Dosa");
		list_2.add("Pakora");
		list_2.add("Dal Tadka");
		list_2.add("Shahi Paneer");
		list_2.add("Tandoori Chicken ");
		list_2.add("Barfi");
		list_2.add("Kalakand");
		list_2.add("Halwa");
		list_2.setBounds(731, 177, 199, 337);
		getContentPane().add(list_2);
		list_2.addItemListener(null);
		list_2.addItemListener(null);
		JLabel lblNewLabel_1 = new JLabel("Sweet ");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(107, 140, 100, 14);
		getContentPane().add(lblNewLabel_1);

		JLabel lblNewLabel_2 = new JLabel("Rice");
		lblNewLabel_2.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(448, 140, 49, 14);
		getContentPane().add(lblNewLabel_2);

		JLabel lblNewLabel_3 = new JLabel("Special Menu");
		lblNewLabel_3.setFont(new Font("Times New Roman", Font.PLAIN, 20));
		lblNewLabel_3.setBounds(742, 132, 169, 31);
		getContentPane().add(lblNewLabel_3);

		JButton btnNewButton = new JButton("Bill");
		btnNewButton.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				int total = 0;
				StringBuilder res = new StringBuilder();
				res.append("Selected items:");
				String s = list.getSelectedItem();

				String s1 = list_1.getSelectedItem();
				String s2 = list_2.getSelectedItem();

				if (s == "Jamun") {
					res.append("\nJamun 30rs");
					total += 30;
				}

				if (s == "kulfi") {
					res.append("\nkulfi 10rs");
					total += 30;
				}
				if (s == "mango mess") {
					res.append("\nmango mess 30rs");
					total += 40;
				}
				if (s == "Bebinca") {
					res.append("\nBebinca 10rs");
					total += 10;
				}
				if (s == "Besan Barfi") {
					res.append("\nBesan Barfi 05rs");
					total += 05;
				}
				if (s == "Nariyal Ladoo") {
					res.append("\nNariyal Ladoo 25rs");
					total += 25;
				}
				if (s == "Badam Katli") {
					res.append("\nBadam Katli 100rs");
					total += 100;
				}
				if (s == "Shrikhand") {
					res.append("\nShrikhand 150rs");
					total += 150;
				}
				if (s == "Basundi") {
					res.append("\nBasundi 70rs");
					total += 70;
				}
				if (s == "Balushahi") {
					res.append("\nBalushahi 30rs");
					total += 30;
				}
				if (s == "Mysore Pak") {
					res.append("\nMysore Pak 10rs");
					total += 10;
				}
				if (s == "Peda") {
					res.append("\nPeda 50rs");
					total += 50;
				}
				if (s == "Kulfi") {
					res.append("\nKulfi 20rs");
					total += 150;
				}
				if (s == "Double ka meetha") {
					res.append("\nDouble ka meetha 60rs");
					total += 60;
				}
				if (s == "Barfi") {
					res.append("\nBarfi 30rs");
					total += 30;
				}
				if (s == "Kalakand") {
					res.append("\nKalakand 100rs");
					total += 100;
				}
				if (s == "Halwa") {
					res.append("\nHalwa 250rs");
				}
				if (s == "Kulfi") {
					res.append("\nKulfi 20rs");
					total += 150;
				}
				if (s == "Jalebi") {
					res.append("\nJalebi 40rs");
					total += 40;
				}
				if (s == "Aamras") {
					res.append("\nAamras 80rs");
					total += 80;
				}
				if (s == "Ras Malai") {
					res.append("\nRas Malai 110rs");
					total += 90;
				}
				if (s == "Kheer") {
					res.append("\nKheer 90rs");
				}
				if (s == "Rasgulla") {
					res.append("\nRasgulla 100rs");
					total += 100;
				}
				if (s == "Kaju Barfi") {
					res.append("\nKaju Barfi 120rs");
				}
				if (s2 == "Palak paneer") {
					res.append("\nPalak paneer 250rs");
					total += 250;
				}

				if (s2 == "kulfi") {
					res.append("\nkulfi 10rs");
					total += 30;
				}
				if (s2 == "mango mess") {
					res.append("\nmango mess 30rs");
					total += 40;
				}
				if (s2 == "Bebinca") {
					res.append("\nBebinca 10rs");
					total += 10;
				}
				if (s2 == "Besan Barfi") {
					res.append("\nBesan Barfi 05rs");
					total += 05;
				}
				if (s2 == "Nariyal Ladoo") {
					res.append("\nNariyal Ladoo 25rs");
					total += 25;
				}
				if (s2 == "Badam Katli") {
					res.append("\nBadam Katli 100rs");
					total += 100;
				}
				if (s2 == "Shrikhand") {
					res.append("\nShrikhand 150rs");
					total += 150;
				}
				if (s2 == "Basundi") {
					res.append("\nBasundi 70rs");
					total += 70;
				}
				if (s2 == "Balushahi") {
					res.append("\nBalushahi 30rs");
					total += 30;
				}
				textArea.setText("your order is successfull \n your bill is :" + res);

			}

		});
		btnNewButton.setBounds(383, 582, 184, 51);
		getContentPane().add(btnNewButton);

		Button button = new Button("previous");
		button.setFont(new Font("Times New Roman", Font.PLAIN, 10));
		button.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HomeDemo hm = new HomeDemo();
				hm.setVisible(true);
				hm.setSize(1400, 1200);
			}
		});
		button.setBounds(10, 21, 124, 31);
		getContentPane().add(button);
		

		setVisible(true);
		setSize(1400, 1200);

		
	

	}

	@Override
	public void itemStateChanged(ItemEvent e) {
		// TODO Auto-generated method stub
		int total = 0;
		StringBuilder res = new StringBuilder();
		res.append("Selected items:");
		String s[] = list.getSelectedItems();

		String s1 = list_1.getSelectedItem();
		String s2 = list_2.getSelectedItem();

		if (s[1] == "kulfi") {
			res.append("\nkulfi 10rs");
			total += 30;
		}
		if (s[2] == "mango mess") {
			res.append("\nmango mess 30rs");
			total += 40;
		}
		if (s[3] == "Bebinca") {
			res.append("\nBebinca 10rs");
			total += 10;
		}
		if (s[4] == "Besan Barfi") {
			res.append("\nBesan Barfi 05rs");
			total += 05;
		}
		if (s[5] == "Nariyal Ladoo") {
			res.append("\nNariyal Ladoo 25rs");
			total += 25;
		}
		if (s[6] == "Badam Katli") {
			res.append("\nBadam Katli 100rs");
			total += 100;
		}
		if (s[7] == "Shrikhand") {
			res.append("\nShrikhand 150rs");
			total += 150;
		}
		if (s[8] == "Basundi") {
			res.append("\nBasundi 70rs");
			total += 70;
		}
		if (s[9] == "Balushahi") {
			res.append("\nBalushahi 30rs");
			total += 30;
		}
		if (s[10] == "Mysore Pak") {
			res.append("\nMysore Pak 10rs");
			total += 10;
		}
		if (s[11] == "Peda") {
			res.append("\nPeda 50rs");
			total += 50;
		}
		if (s[12] == "Kulfi") {
			res.append("\nKulfi 20rs");
			total += 150;
		}
		if (s[13] == "Double ka meetha") {
			res.append("\nDouble ka meetha 60rs");
			total += 60;
		}
		if (s[14] == "Barfi") {
			res.append("\nBarfi 30rs");
			total += 30;
		}
		if (s[15] == "Kalakand") {
			res.append("\nKalakand 100rs");
			total += 100;
		}
		if (s[16] == "Halwa") {
			res.append("\nHalwa 250rs");
		}
		if (s[17] == "Kulfi") {
			res.append("\nKulfi 20rs");
			total += 150;
		}
		if (s[18] == "Jalebi") {
			res.append("\nJalebi 40rs");
			total += 40;
		}
		if (s[19] == "Aamras") {
			res.append("\nAamras 80rs");
			total += 80;
		}
		if (s[20] == "Ras Malai") {
			res.append("\nRas Malai 110rs");
			total += 90;
		}
		if (s[21] == "Kheer") {
			res.append("\nKheer 90rs");
		}
		if (s[22] == "Rasgulla") {
			res.append("\nRasgulla 100rs");
			total += 100;
		}
		if (s[23] == "Kaju Barfi") {
			res.append("\nKaju Barfi 120rs");
		}
		
		if (s2 == "Palak paneer") {
			res.append("\nPalak paneer 250rs");
			total += 250;
		}

		if (s2 == "kulfi") {
			res.append("\nkulfi 10rs");
			total += 30;
		}
		if (s2 == "mango mess") {
			res.append("\nmango mess 30rs");
			total += 40;
		}
		if (s2 == "Bebinca") {
			res.append("\nBebinca 10rs");
			total += 10;
		}
		if (s2 == "Besan Barfi") {
			res.append("\nBesan Barfi 05rs");
			total += 05;
		}
		if (s2 == "Nariyal Ladoo") {
			res.append("\nNariyal Ladoo 25rs");
			total += 25;
		}
		if (s2 == "Badam Katli") {
			res.append("\nBadam Katli 100rs");
			total += 100;
		}
		if (s2 == "Shrikhand") {
			res.append("\nShrikhand 150rs");
			total += 150;
		}
		if (s2 == "Basundi") {
			res.append("\nBasundi 70rs");
			total += 70;
		}
		if (s2 == "Balushahi") {
			res.append("\nBalushahi 30rs");
			total += 30;
		}
		textArea.setText("your order is successfull \n your bill is :" + res);

	}
}

class BackgroundPaneld7 extends JPanel {

	private static final long serialVersionUID = 1L;
	private Image backgroundImage;

	public BackgroundPaneld7(String imagePath) {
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

/*
if (s[1] == "kulfi") {
	res.append("\nkulfi 10rs");
	total += 30;
}
if (s[2] == "mango mess") {
	res.append("\nmango mess 30rs");
	total += 40;
}
if (s[3] == "Bebinca") {
	res.append("\nBebinca 10rs");
	total += 10;
}
if (s[4] == "Besan Barfi") {
	res.append("\nBesan Barfi 05rs");
	total += 05;
}
if (s[5] == "Nariyal Ladoo") {
	res.append("\nNariyal Ladoo 25rs");
	total += 25;
}
if (s[6] == "Badam Katli") {
	res.append("\nBadam Katli 100rs");
	total += 100;
}
if (s[7] == "Shrikhand") {
	res.append("\nShrikhand 150rs");
	total += 150;
}
if (s[8] == "Basundi") {
	res.append("\nBasundi 70rs");
	total += 70;
}
if (s[9] == "Balushahi") {
	res.append("\nBalushahi 30rs");
	total += 30;
}
if (s[10] == "Mysore Pak") {
	res.append("\nMysore Pak 10rs");
	total += 10;
}
if (s[11] == "Peda") {
	res.append("\nPeda 50rs");
	total += 50;
}
if (s[12] == "Kulfi") {
	res.append("\nKulfi 20rs");
	total += 150;
}
if (s[13] == "Double ka meetha") {
	res.append("\nDouble ka meetha 60rs");
	total += 60;
}
if (s[14] == "Barfi") {
	res.append("\nBarfi 30rs");
	total += 30;
}
if (s[15] == "Kalakand") {
	res.append("\nKalakand 100rs");
	total += 100;
}
if (s[16] == "Halwa") {
	res.append("\nHalwa 250rs");
}
if (s[17] == "Kulfi") {
	res.append("\nKulfi 20rs");
	total += 150;
}
if (s[18] == "Jalebi") {
	res.append("\nJalebi 40rs");
	total += 40;
}
if (s[19] == "Aamras") {
	res.append("\nAamras 80rs");
	total += 80;
}
if (s[20] == "Ras Malai") {
	res.append("\nRas Malai 110rs");
	total += 90;
}
if (s[21] == "Kheer") {
	res.append("\nKheer 90rs");
}
if (s[22] == "Rasgulla") {
	res.append("\nRasgulla 100rs");
	total += 100;
}
if (s[23] == "Kaju Barfi") {
	res.append("\nKaju Barfi 120rs");
}
}
if (s2 == "Palak paneer") {
	res.append("\nPalak paneer 250rs");
	total += 250;
}

if (s2 == "kulfi") {
	res.append("\nkulfi 10rs");
	total += 30;
}
if (s2 == "mango mess") {
	res.append("\nmango mess 30rs");
	total += 40;
}
if (s2 == "Bebinca") {
	res.append("\nBebinca 10rs");
	total += 10;
}
if (s2 == "Besan Barfi") {
	res.append("\nBesan Barfi 05rs");
	total += 05;
}
if (s2 == "Nariyal Ladoo") {
	res.append("\nNariyal Ladoo 25rs");
	total += 25;
}
if (s2 == "Badam Katli") {
	res.append("\nBadam Katli 100rs");
	total += 100;
}
if (s2 == "Shrikhand") {
	res.append("\nShrikhand 150rs");
	total += 150;
}
if (s2 == "Basundi") {
	res.append("\nBasundi 70rs");
	total += 70;
}
if (s2 == "Balushahi") {
	res.append("\nBalushahi 30rs");
	total += 30;
}
textArea.setText("your order is successfull \n your bill is :" + res);

}	


}*/