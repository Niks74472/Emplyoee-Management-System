package employee.management.system;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class Register extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel ghnjk;
	private JTextField tf1;
	private JTextField tf2;
	private JTextField tf3;

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Register frame = new Register();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
   public Register() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 714, 498);
		ghnjk = new JPanel();
		ghnjk.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(ghnjk);
		ghnjk.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("USERNAME");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(155, 88, 142, 31);
		ghnjk.add(lblNewLabel);
		
		tf1 = new JTextField();
		tf1.setBounds(416, 88, 96, 19);
		ghnjk.add(tf1);
		tf1.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("REGISTRATION");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 22));
		lblNewLabel_1.setBounds(251, 35, 178, 19);
		ghnjk.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("PASSWORD");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(155, 178, 142, 31);
		ghnjk.add(lblNewLabel_2);
		
		tf2 = new JTextField();
		tf2.setBounds(416, 188, 96, 19);
		ghnjk.add(tf2);
		tf2.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("PHONE NUMBER");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel_3.setBounds(143, 273, 178, 31);
		ghnjk.add(lblNewLabel_3);
		
		tf3 = new JTextField();
		tf3.setFont(new Font("Tahoma", Font.PLAIN, 16));
		tf3.setBounds(416, 279, 96, 19);
		ghnjk.add(tf3);
		tf3.setColumns(10);
		
		
		JButton btnregister = new JButton("REGISTER");
		btnregister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Connection c;
				Statement s;
				try
				{
					
					
					Class.forName("com.mysql.cj.jdbc.Driver");
		            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/emplyoeemanagementsystem","root", "");
		            System.out.println("Connection done");
		            s = c.createStatement();
		            
		            String un= tf1.getText();
					String pass=tf2.getText();
					String ph = tf3.getText();
					if ((un.isEmpty() ==  false )&&(pass.isEmpty() ==  false)&&(ph.isEmpty() ==  false))
					{
					PreparedStatement ps;
					String sql="insert into login values(?,?,?)";
					ps=c.prepareStatement(sql);
					ps.setString(1,un);
					ps.setString(2,pass);
			
					ps.setString(3,ph);
					ps.executeUpdate();
					JOptionPane.showMessageDialog(btnregister, "Regestration Success");
					Login log = new Login();
	        		log.setVisible(true);
	        		dispose();
					}
					else
					{
						JOptionPane.showMessageDialog(btnregister, "Please enter all details");
					}
					
				  
					
					
					
				}
				catch(Exception ec)
				{
					ec.printStackTrace();
				}
				
				
				
			}
		});
		btnregister.setFont(new Font("Tahoma", Font.PLAIN, 18));
		btnregister.setBounds(295, 389, 115, 19);
		ghnjk.add(btnregister);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\Asus\\Downloads\\r.jpg (1).jpg"));
		lblNewLabel_4.setBounds(-20, -32, 710, 493);
		ghnjk.add(lblNewLabel_4);
	}
}
