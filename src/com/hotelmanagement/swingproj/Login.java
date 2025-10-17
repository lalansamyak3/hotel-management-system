package com.hotelmanagement.swingproj;

import java.awt.*;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;



public class Login extends JFrame implements ActionListener{
	//we need to make jtextfield as global for username,password so we can accessn it inside the action performed method
	//we need to access them so that action performed take the value of password and username the user enter and match it with the 
	//the one there in the database
	JTextField username,pass;
	JButton login,cancel;
	//constructor created
	Login(){
		getContentPane().setBackground(Color.white);
		//to have background color of wjhole frame
		setLayout(null);
		//layout taken as null means we will create our own using setBounds()
		JLabel user=new JLabel("USERNAME");
		//creating a place for username
		//setbounds means set location and sizesetbounds(x se dist,y se dist,length,breadth)
		//add the component to the frame
		user.setBounds(40,20,100,30);
		add(user);
		
		//creating a username fielsd to allow user to enter username
	   username=new JTextField();
		username.setBounds(150,20,150,30);
		add(username);
		
		
		
		//creating a password field to enter opassowrd just changing the y se location so
		//both a properverticall
		JLabel password=new JLabel("PASSWORD");
		password.setBounds(40,80,100,30);
		add(password);
		
		//allowing user to enter password 
		 pass=new JTextField();
		pass.setBounds(150, 80, 150,30);
		add(pass);
		
		//creating a button of login and submit
		login=new JButton("login");
		login.setBounds(40, 150, 120, 30);
		login.setBackground(Color.PINK);       // light pink background
		login.setForeground(Color.BLACK);  
		//addAction is used because when you clicklogin it act as action and redirect you
		login.addActionListener(this);
	    // black text

		add(login);
		//cancel button close tonsubmit menas havuing same location from y but from x 
		//size of login and position=40+120=160 so we need to create cancel after 160 
		 cancel=new JButton("cancel");
		cancel.setBounds(180,150,120,30);
		cancel.setBackground(Color.PINK);       // light pink background
		cancel.setForeground(Color.BLACK);  
		//click on cancel and redirect act as action of form like in html
		cancel.addActionListener(this);
		add(cancel);
		
		//to add image also we need image icon=new imageicon(System.resource)then just after that
		//pass it to jlabel then use jlabel objects of jlabel in setbound and add it finally
		 ImageIcon i2 = new ImageIcon(getClass().getResource("/iconsss/best.jpg"));
		 Image i3 = i2.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
		 ImageIcon i4=new ImageIcon(i3);
		 JLabel image=new JLabel(i4);
		 image.setBounds(350,10,230,230);
		 add(image);
		
		
		
		
		
		
		
		
		
		
		
		
		setBounds(500,200,600,300);
		setVisible(true);
	
		
	}
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource() == login) {
			//getsource is used to see which button is clicked either login or cancel based on
			//which it do its work
			String user=username.getText();
			//to get data from textfield of username;
			String password1=pass.getText();
			//to get password from textfield pass ;
			try {
				conn c=new conn();
				//creating an object of connection class
				
				String query="Select * from login where username= '"+ user +"' and password='"+ password1 +"'";
				//taking or matching entries of database with the one entered by the user it sees 
				//both username of database is same as the neterd username(which we taken in user using gettext()
				//also matches for the password field are same or not uer entered one and databse password
				ResultSet rs=c.s.executeQuery(query);
				//we have only created upto statement in our conn class(connection jdbc) so we need the reslt here 
				//so we used c=connection object s=statement object excecutequery to excecute and store in rs
				if(rs.next()) {
					//if username and password matches to the one in databse do this
					setVisible(false);
					//to make frame not visble 
					new DashBoard();
					//invoked constructor of dfashborad so frame of dashboard will be opened
					//take to dashboard where all the things in constructor will excecute
					//of dashborad will excecute
					
					
					
					
				}else {
					//if any of the one username or password enterd by user doesnt matches with databse do this 
					JOptionPane.showMessageDialog(null,"invalid username or password");
					setVisible(false);
					
				}
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			
		}
		else if(ae.getSource() == cancel) {
			setVisible(false);
		}
		
	}

	public static void main(String[] args) {
		new Login();  

	}

}
