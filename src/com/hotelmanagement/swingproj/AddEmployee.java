package com.hotelmanagement.swingproj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
//1 for action to redirect implement action listner then on the button on clicking oin which redirect should occur use 
//addactionlIstener then implement method of ActionListner which is action perfoirmed as 
//addEmployee is implementing class so it should implement all the methods of interface if not implementing iuse abstract before class name
public class AddEmployee extends JFrame implements ActionListener{
	
	//globally declaring the textfield so we can use it in actionperformed method
	JTextField tfname, tfage,tfsalary, tfemail, tfphone,tfaadhar  ;
	JRadioButton rbmale,rbfemale;
	 JButton submit;
	 JComboBox cbjob;

    AddEmployee() {
        // no layout manager, manual positioning
        setLayout(null);

     
        // NAME
        JLabel lblname = new JLabel("NAME");
        lblname.setBounds(60, 30, 120, 30);
        lblname.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblname);
       tfname = new JTextField();
        tfname.setBounds(200, 30, 150, 30);
        add(tfname);

        
        
        
        // AGE 
        JLabel lblage = new JLabel("AGE");
        lblage.setBounds(60, 80, 120, 30);
        lblage.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblage);
       tfage = new JTextField();
        tfage.setBounds(200, 80, 150, 30);
        add(tfage);
        
        
        
        
        //gender
        JLabel lblgender = new JLabel("GENDER");
        lblgender.setBounds(60, 130, 120, 30);
        lblgender.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblgender);
        //to create a radiobutton for selection of male or female
   rbmale=new JRadioButton("Male");
        rbmale.setFont(new Font("Tahoma",Font.ITALIC,14));
        rbmale.setBounds(200,130,100,40);
        rbmale.setBackground(Color.WHITE);
        add(rbmale);
        //craeting a radiobutton for female
        rbfemale=new JRadioButton("Female");
        rbfemale.setFont(new Font("Tahoma",Font.ITALIC,14));
        rbfemale.setBounds(320,130,100,30);
        rbfemale.setBackground(Color.WHITE);
        add(rbfemale);
     // Group them so only one can be selected
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbmale);
        genderGroup.add(rbfemale);
        
       
        
        
        
        
        //labelling for job
        JLabel lbljob = new JLabel("JOB");
        lbljob.setBounds(60, 180, 120, 30);
        lbljob.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lbljob);
        //creating drop down 
        String str[]= {"front desk clerk","porters","housekeeping","kitchenstaff","room service","chef","driver","waiter/waitress","Manager","Accountant"
        };
         cbjob=new JComboBox(str);
        cbjob.setFont(new Font("seriff",Font.ITALIC,12));
        cbjob.setBackground(Color.BLACK);
        cbjob.setForeground(Color.RED);
        cbjob.setBounds(200, 180,150, 30);
        add(cbjob);
        
        
        //for salary
        JLabel lblsalary = new JLabel("SALARY");
        lblsalary .setBounds(60,230, 120, 30);
        lblsalary .setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblsalary );
        tfsalary = new JTextField();
        tfsalary.setBounds(200,230, 150, 30);
        add( tfsalary);
        
        
        //for phone
        JLabel lblphone= new JLabel("Phone");
        lblphone .setBounds(60,280, 120, 30);
        lblphone.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblphone );
        tfphone = new JTextField();
        tfphone.setBounds(200,280, 150, 30);
        add(tfphone);
        
        
        //for email
        JLabel lblemail= new JLabel("Email");
        lblemail .setBounds(60,330, 120, 30);
        lblemail.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblemail);
   tfemail = new JTextField();
        tfemail.setBounds(200,330, 150, 30);
        add(tfemail);
        
        
        
        //addhar ke liye
        JLabel lblaadhar= new JLabel("Aadhar");
        lblaadhar .setBounds(60,380, 120, 30);
        lblaadhar.setFont(new Font("Tahoma", Font.ITALIC, 17));
        add(lblaadhar);
   tfaadhar = new JTextField();
   tfaadhar .setBounds(200,380, 150, 30);
        add(tfaadhar );
        
        
        
        submit = new JButton("SUBMIT");
        submit.setOpaque(true);
        submit.setFont(new Font("Tahoma", Font.BOLD, 14));
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(200, 430, 150, 40);
        //creating so that on clicking it will redirect us to next  2
        submit.addActionListener(this);
        add(submit);
        
        
        //adding image
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("iconsss/staff.jpg"));
    
        Image i2=i1.getImage().getScaledInstance(450,450,Image.SCALE_DEFAULT);
       ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(380,60,480,350);
        add(image);
        

        
        
        
        
        // frame background color
        getContentPane().setBackground(Color.PINK);

        // frame size and location
        setBounds(350, 200, 850, 540);

       
        // make frame visible
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae) {
    	//to take name enterd by user
    	String name=tfname.getText();
    	//get text()returns the name
    	String age=tfage.getText();
    
    	//getting the salary
    	String salary=tfsalary.getText();
    	
    	String phone=tfphone.getText();
    	
    	String email=tfemail.getText();
    	String aadhar=tfaadhar.getText();
    
    	
    	
    	//for gender to see which one male or female is selected
    	String gender=null;
    	//isSelected is resp for seeing which one is selected male or female
    	//take out values of radio we need isSelected();
    	if(rbmale.isSelected()) {
    		gender="Male";
    	}
    	else {
    		gender="Female";
    	}
    	
    	
    	//to take values from combobox we need method like getSelectedItem()-it returns you a object
    	String job=(String)cbjob.getSelectedItem();
    	try {
    		//create a table of employee in your hotelmanagementssystem which was having table for login also
    		//create fiels of name,age,gender,salary,addhear,etcc
    		//whenever need to acces database create object of connection class that is conn
    		conn f=new conn();
    		String query = "INSERT INTO employee VALUES('"
    		        + name + "','" 
    		        + age + "','" 
    		        + gender + "','" 
    		        + job + "','" 
    		        + salary + "','" 
    		        + phone + "','" 
    		        + email + "','" 
    		        + aadhar + "')";
    		int rowaffected=f.s.executeUpdate(query);
    		if(rowaffected>0) {
    			//if rowaffected is greater than 0 menas data is inserted successfully 
    			//so
    			//just to show the message on successfully insertion of data
    			JOptionPane.showMessageDialog(null, "Employee aree added successfully");
    			//current frame become invisible
    			setVisible(false);
    			
    			
    		}
    		else {
    			JOptionPane.showMessageDialog(null,"invalid data of employee or all fields not filled");
    		}
    		

    		
    	}catch(Exception e) {
    		e.getMessage();
    	}
    	
    	
    	
    	
    	
    	
    }

    public static void main(String[] args) {
    	//i added this as my background color was not working so i added this and used it where i need it by object.opaque()
    	
    	try {
	        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
        new AddEmployee();
    }
}
