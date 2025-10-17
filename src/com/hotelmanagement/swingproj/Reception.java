package com.hotelmanagement.swingproj;
import javax.swing.*;//for extending the jframe it is needed
import java.awt.event.*;//for implementing acttion listner
//we created many button so we just use that buttons as obj.addlistner()
//so to open the frame this obj.addlistner will act to redirect to action perfomed method of action listner
//where we will se if addcustomer is cicked we will open that frame if checkout is clicked open that and if 
//rooms is clicked it will open that frame 
//here they are buttons so will use getsource ==object of that particular button if ytthey were menu item we 
//use addactioncommand.equls and compare it with the whatever written in its Jlbel of menuitem vvvimp
//also need to make all button as global to aceess it in our  actionperformed method
import java.awt.*;

public class Reception extends JFrame implements ActionListener{
    JButton rooms,newCustomer,department,allemployee,customers,managerinfo,checkout,update,roomStatus1,pickup,searchRoom,logout;
	
    Reception() {
      //frame ka size and location respt to screen
        setBounds(350, 200, 800, 570);
        setLayout(null);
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

        newCustomer=new JButton("New Customer Form");
        newCustomer.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        newCustomer.setBounds(10,30,200,30);
        newCustomer.addActionListener(this);
        //to see if this is clicked and to redirect it to action performed method 
        newCustomer.setFont(new Font("seriff",Font.BOLD,14));
        newCustomer.setBackground(Color.PINK);
        //this is used for border 
        newCustomer.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));


        newCustomer.setForeground(Color.BLACK);
       

        add(newCustomer);
        
        //creating for rooms info storing
        rooms=new JButton("Rooms");
        rooms.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        rooms.setBounds(10,70,200,30);
        rooms.setFont(new Font("seriff",Font.BOLD,14));
        //this is used to redirect us so that when this is clicked firstly we use setsource to see which one is clicked under 
        //reception using action performed if this one is clicked just invoke the class rooms to get to the room info
        rooms.addActionListener(this);
        rooms.setBackground(Color.PINK);
        rooms.setForeground(Color.BLACK);
        rooms.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(rooms);
        
        
        //creating department for budjjet managemnet
         department=new JButton("Department");
        department.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        department.setBounds(10,110,200,30);
        department.setFont(new Font("seriff",Font.BOLD,14));
        //this is used to redirect to actionperformed method pf actionlistener
        department.addActionListener(this);
   department.setBackground(Color.PINK);
   department.setForeground(Color.BLACK);
   department.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(department);
        
        
        
        //button give imfo about no of employee workingf and threr details 
         allemployee=new JButton("All Employee");
        allemployee.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        allemployee.setBounds(10,150,200,30);
        allemployee.setFont(new Font("seriff",Font.BOLD,14));
        allemployee.setBackground(Color.PINK);
        allemployee.setForeground(Color.BLACK);
        allemployee.addActionListener(this);
        allemployee.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(allemployee);
        
        
        
        //this button will tell about no of person who is checked in or staying my hotel
       customers=new JButton("Customer info");
        customers.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        customers.setBounds(10,190,200,30);
        customers.setFont(new Font("seriff",Font.BOLD,14));
        customers.setBackground(Color.PINK);
        customers.setForeground(Color.BLACK);
        customers.addActionListener(this);
        customers.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(customers);
        
        
        
        
        //button to store info of manager
         managerinfo=new JButton("Manager info");
        managerinfo.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        managerinfo.setBounds(10,230,200,30);
        managerinfo.setFont(new Font("seriff",Font.BOLD,14));
        managerinfo.setBackground(Color.PINK);
        managerinfo.setForeground(Color.BLACK);
        managerinfo.addActionListener(this);
        managerinfo.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(managerinfo);
        
        
        
        //button for the customer who is checking out to see the remaining about and checkout them
      checkout=new JButton("Checkout");
        checkout.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        checkout.setBounds(10,270,200,30);
        checkout.setFont(new Font("seriff",Font.BOLD,14));
        checkout.setBackground(Color.PINK);
        checkout.setForeground(Color.BLACK);
        checkout.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(checkout);
        
        
        
        
        
        
        //pending status ke liye button banaya h
      update=new JButton("Update Status");
        update.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        update.setBounds(10,310,200,30);
        update.setFont(new Font("seriff",Font.BOLD,14));
        update.setBackground(Color.PINK);
        update.setForeground(Color.BLACK);
        update.addActionListener(this);
        update.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(update);
        
        
        
        
        
        
        
        
        
     // room status when customer told the room is dirty need some other room or clean room use this
      roomStatus1 = new JButton("Update Room Status");
        roomStatus1.setOpaque(true);   // Makes the component fully opaque
        roomStatus1.setBounds(10, 350, 200, 30);
        roomStatus1.setFont(new Font("serif", Font.BOLD, 14));
        roomStatus1.setBackground(Color.PINK);
        roomStatus1.setForeground(Color.BLACK);
        roomStatus1.addActionListener(this);
        roomStatus1.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(roomStatus1);

        
        
        
        //pickup service customer ko pickup ke liye koon jaega or konsi car
       pickup=new JButton("PickUp Service");
        pickup.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        pickup.setBounds(10,390,200,30);
        pickup.setFont(new Font("seriff",Font.BOLD,14));
        pickup.setBackground(Color.PINK);
        pickup.setForeground(Color.BLACK);
        pickup.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(pickup);
        
        
        
        
        
        //search for a room which room is available and single bed kitne availbale and double bed kitne h 
        //dirty h or clean h search karke dekhna room ke baare me
         searchRoom=new JButton("Search Room");
        searchRoom.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        searchRoom.setBounds(10,430,200,30);
        searchRoom.setFont(new Font("seriff",Font.BOLD,14));
        searchRoom.setBackground(Color.PINK);
        searchRoom.setForeground(Color.BLACK);
        searchRoom.addActionListener(this);
        searchRoom.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(searchRoom);
        
        
        
        
        
        
        //
        JButton logout=new JButton("Logout");
        logout.setOpaque(true);   // Makes the component fully opaque
        //button for new customer filling form
        logout.setBounds(10,470,200,30);
        logout.setFont(new Font("seriff",Font.BOLD,14));
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(logout);
        
        
        
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("iconsss/recep.jpg"));
        
        Image a=i1.getImage().getScaledInstance(700,600,Image.SCALE_DEFAULT);
        ImageIcon i2=new ImageIcon(a);
        JLabel image=new JLabel(i2);
         image.setBounds(250,30,500,470);
         JLabel t=new JLabel("Hotel Recption");
         t.setBounds(175,60,200,80);
         t.setFont(new Font("Serif",Font.ITALIC,30));
         image.add(t);
         JLabel m=new JLabel("Hotel Recption");
         m.setBounds(220,320,200,80);
         m.setFont(new Font("Serif",Font.ITALIC,20));
         image.add(m);
         
         
         
         
         add(image);
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        setVisible(true); // 👈 moved here (after setting content pane)
    }
    public void actionPerformed(ActionEvent ae) {
    	if(ae.getSource() == newCustomer) {
    		setVisible(false);
    		//recption frame should be closed 
    		//and open the addcustomer frame
    		new AddCustomer();
    	}
    	else if(ae.getSource() == rooms){
    		setVisible(false);
    		new Room();//this is the frame to see the room info where we fetch the dynamic data from table using rs2xml
    		
    	}else if(ae.getSource()== department) {
    		setVisible(false);
    		//close reception frame and color department constructor and its frame will be invoked
    		new Department();
    		
    	}else if(ae.getSource()== allemployee) {
    		setVisible(false);
    		//close the recption frame and call the employeedetails class constructor to get details by running the query using 
    		//rs2.xml
    		new Employeedetails();
    		
    		
    	}
    	else if(ae.getSource()== managerinfo) {
    		setVisible(false);
    		//close the recption frame and call the employeedetails class constructor to get details by running the query using 
    		//rs2.xml
    		new  Managerinfo();
    		
    		
    	}else if(ae.getSource()== customers) {
    		setVisible(false);
    		new customerinfo();
    		//close the recption frame and call the employeedetails class constructor to get details by running the query using 
    		//rs2.xml
    		
    	}else if(ae.getSource()==searchRoom ) {
    		//now we are checking if checked room is cklicked or not comparing using getSource==object of that button
    		setVisible(false);
    		new SearchRoom();
    	}
    	else if(ae.getSource()== update ) {
    		//now we are checking if checked room is cklicked or not comparing using getSource==object of that button
    		setVisible(false);
    		new UpdateCheck();
    	}else if(ae.getSource()==   roomStatus1) {
    		setVisible(false);
    		new UpdateRoomStatus();
    	}
    	
    	
    		
    	
    }

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
      
    

        new Reception();
    }
}
