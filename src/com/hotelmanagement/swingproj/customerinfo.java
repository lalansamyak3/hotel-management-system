package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;
//this we created just for manager info we dont to find info of manager from emploeyyee if there are to many entery in table
//so to find managerinbfo fastly we created this

public class customerinfo extends JFrame implements ActionListener{
	JTable table;
	JButton back;
	 customerinfo(){
		
		setLayout(null);
		setBounds(200,150,1100,550);
		
		 // 🌈 Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color start = new Color(144, 238, 144);   // light green
                Color end   = Color.YELLOW;               // yellow
   
                GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(null);   
        setContentPane(gradientPanel);
    
		
		
		
		
		
		//creating  heading here
	 JLabel u=new JLabel("Customer details");
	 u.setFont(new Font("Serif",Font.BOLD,27));
	 u.setBounds(390,10,300,40);
	 add(u);
	 
	 
	 
	 
	 
	 //we have to add heading manually as rs2xml only allow us to eneter the data from our query as we
	 //run query so query will have all rthe data so setModel()just akllow us to store that data in table 
		JLabel m=new JLabel("            id                           number                      name                      roomno                      gender                        country                    time                        deposit");    
				m.setBounds(10,30,1100,40);
				add(m);
		
		
		table=new JTable();
		table.setBounds(50,60,1000,400);
		add(table);
		try {
			conn r=new conn();
			String query="Select * from customerinfo";
			ResultSet rs=r.s.executeQuery(query);
			table.setModel(DbUtils.resultSetToTableModel(rs));
		
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		back=new JButton("BAck");
			back.setBackground(Color.BLACK);
			back.setForeground(Color.WHITE);
			back.setBounds(120,470,150,30);
			back.addActionListener(this);
			
            add(back);
		
			
		
		
		
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent ae) {

		setVisible(false);
		JOptionPane.showMessageDialog(null,"you just press back");
		new Reception();
		
		
	}
	public static void main(String[]args) {
		 try {
		        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		new  customerinfo();
		
	}
}
