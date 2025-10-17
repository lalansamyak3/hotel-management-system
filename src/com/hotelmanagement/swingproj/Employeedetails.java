package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;
//department money is distributed into many dept but reception person can only see the money in table but not 
//enetr the money he can only see the money alloactaed to various department so
//here also we just just take the data from the table use the select query same like the room table and
//select will fecth data but to store in the table we into our table we created as Jtanble we need 
//rs2xml.jar we aleready imported it just use its method setModel(resultsert obj)which will take resultset Object

public class Employeedetails extends JFrame implements ActionListener{
	JTable table;
	JButton back;
	 Employeedetails (){
		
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
        
    	ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("iconsss/deptdetails.jpg"));
		Image i2=i1.getImage().getScaledInstance(350,350,Image.SCALE_DEFAULT);
		ImageIcon i3=new ImageIcon(i2);  
		JLabel image=new JLabel(i3);
		image.setBounds(760,70,350,350);
		add(image);
		
		
		
		
		
		//creating  heading here
	 JLabel u=new JLabel("Employee details");
	 u.setFont(new Font("Serif",Font.BOLD,27));
	 u.setBounds(300,10,300,40);
	 add(u);
	 
	 
	 
	 
	 
	 //we have to add heading manually as rs2xml only allow us to eneter the data from our query as we
	 //run query so query will have all rthe data so setModel()just akllow us to store that data in table 
		JLabel m=new JLabel("  name      age      gender             job               salary            phone         email              aadhar");
				m.setBounds(10,30,600,40);
				add(m);
		
		
		table=new JTable();
		table.setBounds(10,60,740,400);
		add(table);
		try {
			conn r=new conn();
			String query="Select * from employee";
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
		new Employeedetails();
		
	}

}
