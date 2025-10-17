package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;




public class UpdateRoomStatus extends JFrame implements ActionListener{
//globally declaring so we can use them in the actionperformed method of actionlistner
	JTextField tfroom,tfavailable,tfstatus;
	Choice ccustomer;
	JButton check,update,back;
	UpdateRoomStatus(){
		
		 JPanel gradientPanel = new JPanel() {
	            @Override
	            protected void paintComponent(Graphics g) {
	                super.paintComponent(g);
	                Graphics2D g2d = (Graphics2D) g;
	                Color start = new Color(25, 25, 112);    // midnight blue
	                Color end   = new Color(0, 0, 0);        // black
 // te
	                GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
	                g2d.setPaint(gp);
	                g2d.fillRect(0, 0, getWidth(), getHeight());
	            }
	        };
	        gradientPanel.setLayout(null);   // 🔒 absolute positions stay the same
	        setContentPane(gradientPanel);// black

		
		
		
		
		
		
		getContentPane().setBackground(Color.BLUE);
		setLayout(null);
		
		
		
		//creating for label
		JLabel text=new JLabel("Update Room Status");
		text.setFont(new Font("Tahoma",Font.PLAIN,20));
		text.setBounds(90,20,200,30);
		text.setForeground(Color.WHITE);
		add(text);
		
		//creating for Customer id
		JLabel ll=new JLabel("Customer id");
		ll.setBounds(30,100,100,30);
		ll.setForeground(Color.WHITE);
		ll.setFont(new Font("Serif",Font.ITALIC,20));
		add(ll);
		
		
		
		//creating for getting customer data like in the addcustomer.java we fetch the data of the addrooms
		//to see which room are available and in the choice thre we only have the avialble rooms 
		//there we used the query like select * from addrooms where availablity="available"
		//thus it will only show the rooms which are available not the rooms which are occupied
		//we get the data thre in query and used jtable to form table but how to put data into the jtable 
		//we can put the data using
		//rs2,.xml which provide us the Model.set()which take argument as resultset object 
		//and * give us all the details of room but we only need availablity so we used getString("availablity to get avalaiblity 
		//details from table nothing else
		//here also we fetch the data of the customer then using getstring only see the deposited money and then subtarct it with 
		//cost of room and tell the money to be paid 
		ccustomer=new Choice();
		ccustomer.setBounds(200,100,150,25);
		add(ccustomer);
		
		
		try {
			conn v=new conn();
			String query="Select * from customerinfo";
			ResultSet rs=v.s.executeQuery(query);
			while(rs.next()) {
				ccustomer.add(rs.getString("number"));
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		
		//room ka label h ye
		JLabel lblroom=new JLabel("Room number");
		lblroom.setBounds(30,200,200,20);
		lblroom.setFont(new Font("Serif",Font.ITALIC,20));
		lblroom.setForeground(Color.WHITE);
	
		add(lblroom);
		
		tfroom=new JTextField();
		tfroom.setBounds(200,200,150,25);
		add(tfroom);
		
		
		
		
		
		//	name ka label he yee
		JLabel lblavailable=new JLabel("Room Availablity");
		lblavailable.setBounds(30,300,200,20);
		lblavailable.setForeground(Color.WHITE);
		lblavailable.setFont(new Font("Serif",Font.ITALIC,20));
		add(lblavailable);
		
		tfavailable=new JTextField();
		tfavailable.setBounds(200,300,150,20);
		add(tfavailable);
		
		
		
		
		
		
		
		//lablelling for checkin time
		JLabel lblstatus=new JLabel("Cleaning status");
		lblstatus.setBounds(30,400,200,20);
		lblstatus.setForeground(Color.WHITE);
		lblstatus.setFont(new Font("Serif",Font.ITALIC,20));
		add(lblstatus);
		
		tfstatus=new JTextField();
		tfstatus.setBounds(200,400,150,25);
		add(tfstatus);
		
		
		
				
		//creating 3 buttons theerse 3 person will have obj.addactionlistenr()so we can redirect to actionperformed
				//then usimg ae.getSource()==button object we will see which button is clicked if check is clicked
				//when we just enter the number means the passport or addhar no which is unique for customer
				//it will automatically fill the remaining entery like the chekin,deposited etc
				//when we click on uodate this is used to update means we will us eupdate query
				//if a customer need to change room then it will excecute update query then details of custiomer from here only
				//will be update
				//
		 check=new JButton("Check");
		check.setOpaque(true);
		check.setBounds(30,440,100,30);
		check.setBackground(Color.BLACK);
		check.setForeground(Color.WHITE);
		//this is used for redirecting purpose only
		check.addActionListener(this);
		add(check);
		
		
		
		update=new JButton("Update");
		update.setOpaque(true);
		 update.setBounds(150,440,100,30);
		 update.setBackground(Color.BLACK);
		 update.setForeground(Color.WHITE);
		
		 //this is used for redirecting
		update.addActionListener(this);
		add( update);
		
		
		
		
		 back=new JButton("Back");
		back.setOpaque(true);
		back.setBounds(270,440,100,30);
		back.addActionListener(this);
		back.setBackground(Color.BLACK);
		back.setForeground(Color.WHITE);
		add(back);
		
	
		
		ImageIcon i2=new ImageIcon(ClassLoader.getSystemResource("iconsss/rooom.jpg"));
		Image i3=i2.getImage().getScaledInstance(550,550,Image.SCALE_DEFAULT);
		ImageIcon i4=new ImageIcon(i3);
		JLabel image=new JLabel(i4);
		image.setBounds(400,50,550,400);
		add(image);
		
		
		
		
		
		
		
		
		
		
		setBounds(300,200,1000,550);
		setVisible(true);
		
		
	}
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() ==check) {
			//when check is clicked with only entering number that is ietherb passprot no or aadhar number
			//it should enter all the things like roomno  of that customer and amt paid etc 
			//so firly we take the item which is selected in Choice using getSelectedItem()
			//amd we store getSelected item so we can use it in query like 
			//String id=ccustomer.isSelectedItem() then the item that is selected we run select * from customer where 
			//number='id' it will give whole data of customer now we have to neter the data indise the the
			//fields which can be done using setText(rs.getString("room")) as query is giving all 
			//but we only need to set particular values in particular textfield which is done by using getString()inside setTrext()
			//for the pending amount 
			
			
			//for roomstatus based on the id of the customer we will search for its details where we only need the ropom number
			//if the customer 
			String id=ccustomer.getSelectedItem();
			String query="Select * from customerinfo where number ='"+id+"'";
			try {
				conn h=new conn();
				ResultSet rs=h.s.executeQuery(query);
				while(rs.next()) {
					tfroom.setText(rs.getString("roomno"));
					
				}//as soonas the roomno is fetched by tfroom.setTExt(rs.getString("roomno")
				//as soon as this is set in the textfield as tfroom of room button in the
				//querry below we use the tfroom.getText() so we need info of all the rooms
				//
				
				
				ResultSet rs1 = h.s.executeQuery("SELECT * FROM addrooms WHERE roomno='" + tfroom.getText() + "'");

				if (rs1.next()) {
				    tfstatus.setText(rs1.getString("cleaningstatus"));   // matches DB column
				    tfavailable.setText(rs1.getString("availablity"));   // matches DB column
				}

				
				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
			
			
			
			
		}
	
			else if(ae.getSource() == update) {
				//normally mene data daal diya h jese hi click on update it will take data fromm
				//fields and update that data of table
				//on clicking update whatever field are there which you enterd it firstly see the room no
				//then it matches room no then on that row update roomnumber availablity,cleaniing status
				//it is important button this will help the reception person
				//to make room room available again as the person change room or logout check 
				//also if room is dirty after cleaning it the reception person can update it as clean
				
			    String number = ccustomer.getSelectedItem();
                String availablity=tfavailable.getText();
			    String room = tfroom.getText();
			    String status=tfstatus.getText();
			    
			

			    try {
			        conn qq = new conn();
                      //when customer has to chnage room or change name or deposited some more money then
			        //it firstly recognize that the customer is there in the table using its passport or addhar number if exist
			        //then only it update the person info if not exist then no eneter of values
			      
			        String query = "UPDATE addrooms SET availablity='" + availablity + 
			                "', cleaningstatus='" + status + 
			                "' WHERE roomno='" + room + "'";


			        int affected = qq.s.executeUpdate(query);

			        if(affected > 0) {
			            JOptionPane.showMessageDialog(null, "Your data is updated successfully");
			            setVisible(false);
			            new Reception();
			        } else {
			            JOptionPane.showMessageDialog(null, "Error updating data");
			        }

			    } catch(Exception e) {
			        e.printStackTrace();
			    }
			}
		else {
			
			setVisible(false);
			JOptionPane.showMessageDialog(null, "you clicked back");
			new Reception();
			
			
		}
		
		
		
		
	}
	public static void main(String[]args) {
		try {
	        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		new UpdateRoomStatus();
	}
}
