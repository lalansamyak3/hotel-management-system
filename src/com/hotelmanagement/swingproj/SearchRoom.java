package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;//firslty improt rs2xml.jar otherwise we have have to manually enetr data to table
public class SearchRoom extends JFrame implements ActionListener{
	JTable table;
	JButton back,submit;
	JComboBox bedType;
	JCheckBox available;
	SearchRoom(){
		
		setLayout(null);
		setBounds(300,200,1050,600);
		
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
		
		
		
		
		//table ke lieye we use JTable so it take 2 argument data and header we are putting data dynamically
		//which will tell us about the room and imfo of them from addroom table 
		//we are fetyching imfio from our addroom table we also need rs2xml jar file so we can directly 
		//enter the data to the table we formed here JTable table
		//creating  heading here
        JLabel m=new JLabel("SearchForRoom ");
	       m.setFont(new Font("Serif",Font.BOLD,20));
			m.setBounds(400,30,200,30);
			add(m);
	 
	 
	 
		
		//we are manually making coloumn header as the method setmodel only takes the dta not header so creating manually 
				
JLabel l=new JLabel("RoomNumber  												   Availablity    									       Status   						  									   Price  						 						         BedType       ");
 l.setFont(new Font("Serif",Font.BOLD,20));
l.setBounds(20,165,1100,30);
add(l);
					
				
				
				
				
				
				
				
				
				JLabel bedty=new JLabel("Bedtype");
			       bedty.setFont(new Font("Serif",Font.BOLD,20));
					bedty.setBounds(50,100,100,20);
					add(bedty);
					String arr[]= {"Single bed","Double bed"};
				bedType=new JComboBox(arr);
				bedType.setBounds(150,100,150,25);
				bedType.setBackground(Color.WHITE);
				add(bedType);
				
				
				
					
			       available=new JCheckBox("only display available");
			       available.setBounds(650,100,150,25);
			       available.setBackground(Color.WHITE);
			       add(available);
			       
					
				
				
				
	
				
				
		table=new JTable();
		table.setBounds(20,200,1000,300);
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
		  back.setOpaque(true);
			back.setBackground(Color.BLACK);
			back.setForeground(Color.WHITE);
			back.setBounds(200,530,150,30);
			back.addActionListener(this);
			add(back);
			
			
			
			
			
			submit=new JButton("Submit");
			submit.setOpaque(true);
			submit.setBackground(Color.BLACK);
			submit.setForeground(Color.WHITE);
			submit.setBounds(600,530,150,30);
			submit.addActionListener(this);
		    submit.addActionListener(this);
            add(submit);
		
			
		
		
		
		setVisible(true);
		
	}
	public void actionPerformed(ActionEvent ae) {
	//here we have multiple buttons so checking which one of the two has been clicked based on which will perform action
		if(ae.getSource()==submit) {
		//JOptionPane.showMessageDialog(null,"you request has been submited");
			//now we will se which checkbox is selected based on which will perform action
			//if single bed the query will be select * from Rooms where bedty='single bed'"
			//if double bed is selected in 
			try {
				//we are creating 2 queries because if the only dispaly available chcekbox is not marked
				//then we will have SELECT * FROM addroom where bedtype=bedtype.isSelectedItem()"
				//this isSelectedItem() is used to get the data from combobox so whatever user eneterd the data it will give it to us
				//if display available is marked in checkbox and also take data from cmbobox
				//in the second case query will be select * from addroom where vaialablity='available' and bedtype=bedtype.isSelected()"
				conn p=new conn();
				String query="select * from addrooms where bedtype ='"+bedType.getSelectedItem()+"'";
				String query1 = "select * from addrooms where availablity='available' and bedtype='" + bedType.getSelectedItem() + "'";
				ResultSet rs;
				if(available.isSelected()) {
					rs=p.s.executeQuery(query1);
				}else {
					rs=p.s.executeQuery(query);
					
				}
				//now rs will either have excecute ans of query or query1 so we now print in table
				table.setModel(DbUtils.resultSetToTableModel(rs));
				
				
				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		
		}else { 
			setVisible(false);
			new Reception();
			JOptionPane.showMessageDialog(null,"you presses back");
		}
		
		
	}
	public static void main(String[]args) {
		 try {
		        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		new SearchRoom ();
		
	}

}