package com.hotelmanagement.swingproj;
import javax.swing.*;//extending jframe 
import java.awt.*;//we need color and property border
import java.sql.*;//we need connection object db connection
import java.util.Date;
import java.awt.event.*;
import java.awt.event.*;   // for ActionListener, ItemListener, MouseListener, etc.
//imported for actionlistner so we can use action listner method that is actionperformed
//here 
public class AddCustomer extends JFrame implements ActionListener{
	
	  JComboBox cbid;
	  JTextField tfnumber ,tfname, tfcountry, tfdeposit;
	  JRadioButton rmale,rfemale;
	  Choice croom;
	  JButton AddCustomer,Back;
	
	  JLabel checkintime;
    AddCustomer() {
        setBounds(300, 250, 850, 570);

        // 🌈 Gradient background panel
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color start = new Color(186, 85, 211);   // Medium Orchid
                Color end   = new Color(75, 0, 130);     // Indigo



                GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        gradientPanel.setLayout(null);   
        setContentPane(gradientPanel);
        
        
        
        
        
        //labelling for heading
        JLabel heading=new JLabel("NEW CUSTOMER FORM");
        heading.setBounds(270,30,350,40);
        heading.setFont(new Font("Serif",Font.ITALIC,30));
        heading.setForeground(Color.BLACK);
        add(heading);
        
        
        
        
        
        //labelling for id
        JLabel id=new JLabel("ID");
        id.setBounds(60,100,40,30);
        add(id);
        //coloumn box for all id
        String abc[]= {"Passport","Aadhar","DrivingLicence","VoterId"};
        cbid=new JComboBox(abc);
        cbid.setBounds(180,100,200,30);
        add(cbid);
        
        
        
        
        //labelling for NUMBER
        JLabel number=new JLabel("Number");
        number.setBounds(60,150,120,30);
        number.setFont(new Font("serif",Font.ITALIC,16));
        add(number);
        //coloumn box for all id
        tfnumber=new JTextField();
        tfnumber.setBounds(180,150,200,30);
        add(tfnumber);
        
        
        
        
        
        
     
        //label for name
        JLabel name=new JLabel("Name");
        name.setFont(new Font("serif",Font.ITALIC,16));
        name.setBounds(60,200,120,30);
        add(name);
        //coloumn box for all id
      tfname=new JTextField();
        tfname.setBounds(180,200,200,30);
        add(tfname);
        
        
        
        
        
        
      //labelling for gender
        JLabel gender=new JLabel("Gender");
        gender.setBounds(60,250,120,30);
        gender.setFont(new Font("serif",Font.ITALIC,16));
        add(gender);
        //creating radio button for male
       rmale=new JRadioButton("Male");
        rmale.setBounds(180,250,100,40);
        add(rmale);
        rfemale=new JRadioButton("Female");
        rfemale.setBounds(280,250,100,40);
        add(rfemale);
        ButtonGroup s=new ButtonGroup();
        s.add(rfemale);
        s.add(rmale);
        
        
        
        
        
        //label for name
        JLabel country=new JLabel("Country");
        country.setFont(new Font("serif",Font.ITALIC,16));
        country.setBounds(60,310,120,30);
        add(country);
        //coloumn box for all id
     tfcountry=new JTextField();
        tfcountry.setBounds(180,310,200,30);
        add(tfcountry);
        
        
        
        
        
        //label for roomno here we will insert ot take value dynamically based on what is there ion our table roomno in 
        //hotelmanagementsystemdatabase here will be using choice as it allow us to insert value even adding externalluy 
        //we need roomno from database so we need to make object of con excecute select and get all detail 
        //from roomtable and we knew Choice allow us to add dynamically or allow us to things lateron too and 
        //isString only take the oarticular value like we only need to iterate threw roomno in the table dont need all
        //we can also use Slect roomno From AddRoom table
        //like function().add() important concept
        JLabel roomno=new JLabel("RoomNo");
        roomno.setFont(new Font("serif",Font.ITALIC,16));
        roomno.setBounds(60,360,160,30);
        add(roomno);
        //coloumn box for all id
        croom = new Choice();
        croom.add("Select Room");   // placeholder

        try {
            conn y = new conn();
            String query = "SELECT * FROM addrooms where availablity='Available'";
            //to see the only the room which are avaiulable not the one which are occupied
            //combine is very benificial as iusing it we can add the data later on too
            //using add method of combine we can add data later onn
            //getString * will give all those rooms full details which are available but we need only roomno not whole 
            //details of those rooms 
            ResultSet rs = y.s.executeQuery(query);
            while (rs.next()) {
                croom.add(rs.getString("roomno"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }

        croom.setBounds(60, 360, 300, 30);
        add(croom);
        // select the placeholder by default
        croom.select("Select Room");

       /* croom =new Choice();
        try {
        	conn y=new conn();
        	String query="Select * FROM addrooms";
        	ResultSet rs=y.s.executeQuery(query);
        	while(rs.next()) {
        		croom.add(rs.getString("roomno"));
        		//Choice has this advantage we can add items later on too 
        	}
        	
     
        }catch(Exception e) {
        	e.printStackTrace();
        }
        croom.setBounds(60,360,310,30);
        add(croom);//no showcasing the selected one 
        */

        
      
        
        
        
        
        
        
        
        JLabel checkin=new JLabel("Checked-in time");
        checkin.setFont(new Font("serif",Font.ITALIC,16));
        checkin.setBounds(60,410,160,30);
        add(checkin);
        
        //we need date and time from system so user cant edit it so we need date class object
        //we need date acc to system not by user nereting so import datetime
        Date date=new Date();
        checkintime=new JLabel("" + date);
        checkintime.setBounds(180,415,200, 16);
        checkintime.setFont(new Font("Raleway",Font.PLAIN,13));
        add(checkintime);
        
        
        
        
//label for deposit
        JLabel deposit=new JLabel("Deposit");
        deposit.setFont(new Font("serif",Font.ITALIC,16));
        deposit.setBounds(60,460,160,30);
        add(deposit);
        //coloumn box for all id
     tfdeposit=new JTextField();
      tfdeposit.setBounds(180,460,200,30);
        add( tfdeposit);
        
        
        
        //craeting buttons
         AddCustomer=new JButton("AddCustomer");
        AddCustomer.setOpaque(true);
        AddCustomer.setBounds(60,510,170,30);
        AddCustomer.setBackground(Color.BLACK);
        AddCustomer.setForeground(Color.WHITE);
        AddCustomer.addActionListener(this);
        add(AddCustomer);
        
      Back=new JButton("Back");
        Back.setBounds(300,510,170,30);
        Back.setBackground(Color.BLACK);
        Back.setForeground(Color.WHITE);
        Back.addActionListener(this);
        add(Back);
        
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("iconsss/addcustomer.jpg"));
        JLabel l=new JLabel(i1);
        l.setBounds(400,50,435,450);
        add(l);
        
       
        
        
        
        
        
        
        
      
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    
        
        
        

        setVisible(true); // 👈 now at the end
    } @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == AddCustomer) {
            System.out.println("Button clicked!");
         
            	/*
            	 ComboBox cbid;
	  JTextField tfnumber ,tfname, tfcountry, tfdeposit;
	  JRadioButton rmale,rfemale;
	  Choice croom;
	  JButton AddCustomer,Back;
	  JLabel checkintime;
	  */	String id=(String)cbid.getSelectedItem();
            	String number=tfnumber.getText();
            	String name=tfname.getText();
            	//for croom we can drirecly take out value using getselecteditem()we dont need to typecaste
            	String roomno1=croom.getSelectedItem();
            	String gender=null;
            	if(rmale.isSelected()) {
            		gender="male";
            	}
            	else {
            		gender="female";
            	} 	String country=tfcountry.getText();
            	String deposit=tfdeposit.getText();
            	String time=checkintime.getText();
            	try {
            		conn k=new conn();
            		//we need two query here as the the room is given to a customer means add the imfo of customer in 
            		//customer tanle and also change room info to occupied from availble
            		String query = "INSERT INTO customerinfo (id, number, name, roomno, gender, country, time, deposit) VALUES ('"
            		        + id + "', '"
            		        + number + "', '"
            		        + name + "', '"
            		        + roomno1 + "', '"
            		        + gender + "', '"
            		        + country + "', '"
            		        + time + "', '"
            		        + deposit + "')";

 //roomno1 taken from text field as the user select the room no it goes to tablle of addrooms and update addroom as 
            		//occupied
            		//as the user selects the roomno1 from here both addcustomer gets its data inserted
            		//and addroom table we update the availablity as occupied
            		//set availablity=occupied where roomno1=roomno where the roomno is the field oof addroom
            		//which gets update d as soon as user enter and submit so roomfield take date in form of text
            		//and then both the customer and adddroom gets updated 
            		
            		String query2 = "UPDATE addrooms SET availablity = 'Occupied' WHERE roomno = '" + roomno1 + "'";

            		
            	
            		k.s.executeUpdate(query);//for inserting data into addcustomer
            		 k.s.executeUpdate(query2);//for updating the addroom table availblity to occupied whichever room taken 
            		 
            		JOptionPane.showMessageDialog(null,"new customer added succesfully");
            		setVisible(false);
            		new Reception();
            	    
            		
            		
            	
            		
            	}
            	catch(Exception e) {
            		e.printStackTrace();
            	}
            	
            	//for croom we can drirecly take out value using getselecteditem()we dont need to typecas

        }
        else {
        	//on clicking back it will be redirected or current frmae will close and reception frame will open
        	JOptionPane.showMessageDialog(null, "you backed");
        	setVisible(false);
        	new Reception();
        }
    }

    public static void main(String args[]) {
    	
    	    
    	
    	  try {
              UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
          } catch (Exception e) {
              e.printStackTrace();
          }
        
        new AddCustomer();
    }
}

