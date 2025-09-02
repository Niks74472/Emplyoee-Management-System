package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener{
    
    JTextField tfusername;
    private JPasswordField tfpassword;
    
    
    Login() {
        
        getContentPane().setBackground(Color.WHITE);
        getContentPane().setLayout(null);
        
        JLabel lblusername = new JLabel("Username");
        lblusername.setBounds(40, 20, 100, 30);
        getContentPane().add(lblusername);
        
        tfusername = new JTextField();
        tfusername.setBounds(150, 20, 150, 30);
        getContentPane().add(tfusername);
        
        JLabel lblpassword = new JLabel("Password");
        lblpassword.setBounds(40, 70, 100, 30);
        getContentPane().add(lblpassword);
        
        JButton login = new JButton("LOGIN");
        login.setBounds(150, 140, 150, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        getContentPane().add(login);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 0, 200, 200);
        getContentPane().add(image);
        
        JButton btnregister = new JButton("REGISTER");
        btnregister.setForeground(new Color(255, 255, 255));
        btnregister.setBackground(Color.BLACK);
        btnregister.setForeground(Color.WHITE);
        btnregister.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		
        		Register reg = new Register();
        		reg.setVisible(true);
        		dispose();
        	}
        });
        btnregister.setFont(new Font("Tahoma", Font.PLAIN, 18));
        btnregister.setBounds(150, 216, 150, 21);
        getContentPane().add(btnregister);
        
        tfpassword = new JPasswordField();
        tfpassword.setBounds(150, 65, 150, 30);
        getContentPane().add(tfpassword);
        
        setSize(600, 300);
        setLocation(450, 200);
        setVisible(true);
        

    }
    
    public void actionPerformed(ActionEvent ae) {
        try {
            String username = tfusername.getText();
            String password = tfpassword.getText();
    
            
            Conn c = new Conn();
            String query = "select * from login where username = '"+username+"' and password = '"+password+"'";
            
            ResultSet rs = c.s.executeQuery(query);
            if (rs.next()) {
                setVisible(true);
                new Home();
            } else {
                JOptionPane.showMessageDialog(null, "Invalid username or password");
                setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        new Login();
    }
}