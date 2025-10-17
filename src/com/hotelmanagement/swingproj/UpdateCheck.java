package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;




public class UpdateCheck extends JFrame implements ActionListener{
//globally declaring so we can use them in the actionperformed method of actionlistner
	JTextField tfroom,tfname,tfcheckin,tfpaid,tfpending;
	Choice ccustomer;
	JButton check,update,back;
	UpdateCheck(){
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
		
		
		
		//creating for label
		JLabel text=new JLabel("Update  Status");
		text.setFont(new Font("Tahoma",Font.PLAIN,20));
		text.setBounds(90,20,200,30);
		text.setForeground(Color.BLUE);
		add(text);
		
		//creating for Customer id
		JLabel ll=new JLabel("Customer id");
		ll.setBounds(30,80,100,30);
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
		ccustomer.setBounds(200,80,150,25);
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
		lblroom.setBounds(30,120,150,20);
		add(lblroom);
		
		tfroom=new JTextField();
		tfroom.setBounds(200,120,150,25);
		add(tfroom);
		
		
		
		
		
		//	name ka label he yee
		JLabel lblname=new JLabel("NAME");
		lblname.setBounds(30,160,150,20);
		add(lblname);
		
		tfname=new JTextField();
		tfname.setBounds(200,160,150,20);
		add(tfname);
		
		
		
		
		
		
		
		//lablelling for checkin time
		JLabel checkin=new JLabel("Check-in Time");
		checkin.setBounds(30,200,200,20);
		add(checkin);
		
		tfcheckin=new JTextField();
		tfcheckin.setBounds(200,200,150,25);
		add(tfcheckin);
		
		
		
		//labelling for amt already paid
		JLabel lblpaid=new JLabel("Amount paid");
		lblpaid.setBounds(30,240,150,20);
		add(lblpaid);
		
		tfpaid=new JTextField();
		tfpaid.setBounds(200,240,150,25);
		add(tfpaid);
		
		
		
		//labelling for amt already paid
				JLabel lblpending=new JLabel("Pending Amount");
				lblpending.setBounds(30,280,150,20);
				add(lblpending);
				
				tfpending=new JTextField();
				tfpending.setBounds(200,280,150,25);
				add(tfpending);
				
				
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
		check.setBounds(30,340,100,30);
		check.setBackground(Color.BLACK);
		check.setForeground(Color.WHITE);
		//this is used for redirecting purpose only
		check.addActionListener(this);
		add(check);
		
		
		
		update=new JButton("Update");
		update.setOpaque(true);
		 update.setBounds(150,340,100,30);
		 update.setBackground(Color.BLACK);
		 update.setForeground(Color.WHITE);
		
		 //this is used for redirecting
		update.addActionListener(this);
		add( update);
		
		
		
		
		 back=new JButton("Back");
		back.setOpaque(true);
		back.setBounds(270,340,100,30);
		back.addActionListener(this);
		back.setBackground(Color.BLACK);
		back.setForeground(Color.WHITE);
		add(back);
		
	
		
		ImageIcon i2=new ImageIcon(ClassLoader.getSystemResource("iconsss/rrr.jpg"));
		JLabel image=new JLabel(i2);
		image.setBounds(400,50,600,200);
		add(image);
		
		
		ImageIcon i3=new ImageIcon(ClassLoader.getSystemResource("iconsss/checkout.jpg"));
		JLabel image1=new JLabel(i3);
		image1.setBounds(400,250,600,200);
		add(image1);
		
		
		
		
		
		
		
		
		setBounds(300,200,980,500);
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
			String id=ccustomer.getSelectedItem();
			String query="Select * from customerinfo where number ='"+id+"'";
			try {
				conn h=new conn();
				ResultSet rs=h.s.executeQuery(query);
				while(rs.next()) {
					tfroom.setText(rs.getString("roomno"));
					tfname.setText(rs.getString("name"));
					tfcheckin.setText(rs.getString("time"));
					tfpaid.setText(rs.getString("deposit"));
					
					//for the pending amount we need to use select * from addrooms where roomno=tfroom"
					//use Resultyset m=c.s.excecute(query)
					/*now we will use while(rs.next){
					 * ccustomer.add(rs.getString("price");
					 * 
					 * }
					 * 
					
				
					*/
					//so we get the room price and we already have the deposited so we subtract it to get the pending amt
					
				}
				
				ResultSet rs1=h.s.executeQuery("select * from addrooms where roomno='"+tfroom.getText()+"' ");
				//we get full imfo of row where roomno isthe one choosen by customer but we 
				//dont need everything just needed price for that we can use getString("price") to get onlyprice
				
				while(rs1.next()) {
					String price=rs1.getString("price");
					int price1=Integer.parseInt(price)-Integer.parseInt(tfpaid.getText());
					//taking the particular price of room suing getString("price")
					//convering to inetgre then again
					//price1=price of room   -    (dircelytly taking values from tfpaid textfield)
					tfpending.setText(""+price1);
					//tfpending textfield pending ka object h jisme we are setting value price of room - paid amt
					
					
				}
				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
			
			
			
			
		}
	
			else if(ae.getSource() == update) {
			    String number = ccustomer.getSelectedItem();

			    String room = tfroom.getText();
			    String name = tfname.getText();
			    String checkin = tfcheckin.getText();
			    String paid = tfpaid.getText();
			    String pending = tfpending.getText();

			    try {
			        conn qq = new conn();
                      //when customer has to chnage room or change name or deposited some more money then
			        //it firstly recognize that the customer is there in the table using its passport or addhar number if exist
			        //then only it update the person info if not exist then no eneter of values
			        // ✅ fixed query (removed extra parenthesis & matched column names)
			        String query = "UPDATE customerinfo SET roomno='" + room + 
			                       "', name='" + name + 
			                       "', deposit='" + paid + 
			                       "', time='" + checkin + 
			                       "' WHERE number='" + number + "'";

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
		new UpdateCheck();
	}
}
