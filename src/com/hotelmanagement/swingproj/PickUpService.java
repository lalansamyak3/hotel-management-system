package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.*;//firslty improt rs2xml.jar otherwise we have have to manually enetr data to table
//isme we have taken the serach frame only and manipulated it just 
//in this we cannot enter car name manully using using combobox if we do that it will be wron
//so we are using select * from driver so it will give all info of driver with car in the driver table
//where we will use combine as it allow us to enter the data later on 
//we will form resultset object and combine object 
//cartype.add(rs.next(getString("car"));
//using this will fetch all the car not all carinfo as whole
//and we will place this above statemnet of query inside while to get all the car
//so our choice box will have car type like
//[TYPE OF CAR] =[wagonr]wagonr is inside choice object
//now based on the car type you selected it should show you the diver having that car
//as soon as someone click on check button then  we will be fetching the data from cars which is(choice) object 
//then run query as select * FRom driver where car='fortuner'
//this will show you all the drivers having car as fortuner 
/*
 * 
 * 
 * 
 * */
 
//
public class PickUpService extends JFrame implements ActionListener{
	JTable table;
	JButton back,submit;
	JComboBox bedType;
	JCheckBox available;
	Choice cars;
	PickUpService(){
		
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
        gradientPanel.setLayout(null);   //  absolute positions stay the same
        setContentPane(gradientPanel);
		
		
		
		
		//table ke lieye we use JTable so it take 2 argument data and header we are putting data dynamically
		//which will tell us about the room and imfo of them from addroom table 
		//we are fetyching imfio from our addroom table we also need rs2xml jar file so we can directly 
		//enter the data to the table we formed here JTable table
		//creating  heading here
        JLabel m=new JLabel("PickUpService ");
	       m.setFont(new Font("Serif",Font.BOLD,20));
			m.setBounds(400,30,200,30);
			add(m);
	 
	 
	 
		
		//we are manually making coloumn header as the method setmodel only takes the dta not header so creating manually 
				
JLabel l=new JLabel("Name  												      						 age  						  									   company  						 						      available                 brand                   gender");
 l.setFont(new Font("Serif",Font.BOLD,20));
l.setBounds(20,165,1100,30);
add(l);
					
				
				
				
				
				
				
				
				//label for car
				JLabel carty=new JLabel("Type Of Cars");
			       carty.setFont(new Font("Serif",Font.BOLD,20));
					carty.setBounds(50,105,200,20);
					add(carty);
               //combine allow us to dymanically take the cars 
					
					cars = new Choice();
			        cars.add("Select car");   // placeholder

			        try {
			            conn y = new conn();
			            String query = "SELECT * FROM driver where availablity='Driver is available'";
			            //availblity=available as if the driver not available means car aslo not availabe
			            //to see the only the room which are avaiulable not the one which are occupied
			            //combine is very benificial as iusing it we can add the data later on too
			            //using add method of combine we can add data later onn
			            //getString * will give all those rooms full details which are available but we need only roomno not whole 
			            //details of those rooms 
			            ResultSet rs = y.s.executeQuery(query);
			            while (rs.next()) {
			                cars.add(rs.getString("model"));
			            }
			        } catch(Exception e) {
			            e.printStackTrace();
			        }

			        cars.setBounds(260, 100, 300, 30);
			        add(cars);
			        // select the placeholder by default
			        cars.select("Select Room");
				
				
				
			       
					
				
				
				
	
				
				
		table=new JTable();
		table.setBounds(20,200,1000,300);
		add(table);
		try {
			conn r=new conn();
			String query="Select * from driver";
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
		
			try {
				conn p=new conn();
			
				String query1 = "select * from driver where availablity='Driver is available' and model='" +cars.getSelectedItem() + "'";
				ResultSet rs;
				
					rs=p.s.executeQuery(query1);
				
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
		new PickUpService ();
		
	}

}