package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;//firslty improt rs2xml.jar otherwise we have have to manually enetr data to table
public class Room extends JFrame implements ActionListener{
	JTable table;
	JButton back;
	Room(){
		
		setLayout(null);
		setBounds(300,150,1000,550);
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("iconsss/seventh.jpg"));
		 // 🌈 Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color start = new Color(144, 238, 144);   // light green
                Color end   = new Color(0, 128, 128);     // te
                GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(null);   // 🔒 absolute positions stay the same
        setContentPane(gradientPanel);
		
		Image i2=i1.getImage().getScaledInstance(550,450,Image.SCALE_DEFAULT);
	
		
		ImageIcon i3=new ImageIcon(i2);  
		JLabel image=new JLabel(i3);
	
		image.setBounds(430,50,550,450);
		
		add(image);
		
		
		//table ke lieye we use JTable so it take 2 argument data and header we are putting data dynamically
		//which will tell us about the room and imfo of them from addroom table 
		//we are fetyching imfio from our addroom table we also need rs2xml jar file so we can directly 
		//enter the data to the table we formed here JTable table
		
		//we are manually making coloumn header as the method setmodel only takes the dta not header so creating manually 
		JLabel m=new JLabel("ROOMNO    availabality    CleaningStatus        price          BedType");
				m.setBounds(10,30,400,40);
				add(m);
		
		
		table=new JTable();
		table.setBounds(10,60,400,400);
		add(table);
		try {
			conn r=new conn();
			String query="Select * from addrooms";
			ResultSet rs=r.s.executeQuery(query);
			table.setModel(DbUtils.resultSetToTableModel(rs));
			//this method is good but still it doesnt give us header we have to create on our own and 
			//place it at correct position using setbounds
			//take the data direcly from table the sql query from here and store  it in our table
			//it is method used to eneter data to the table we have taken data from our sql tabble now just adding the data
			//to the table but this method take argument as resultsetr object
			
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		back=new JButton("BAck");
			back.setBackground(Color.BLACK);
			back.setForeground(Color.WHITE);
			back.setBounds(120,470,150,30);
			back.addActionListener(this);
			//if we have not used this actionListner it would have not taken ius to actionperformed method below
			//where we will wriete the implementation based o the button which ioone is pressed
            add(back);
		
			
		
		
		
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent ae) {
	//here we only hacve one button so on the backbutton itself we make come here
		//no other button so no need of condition statements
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
		new Room();
		
	}

}
