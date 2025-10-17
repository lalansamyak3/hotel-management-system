package com.hotelmanagement.swingproj;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.GradientPaint;
import java.sql.*;



public class AddDriver extends JFrame implements ActionListener {
	JTextField tfname,tfage,tfcompany,tfmodel;
	JRadioButton male,female;
	 JComboBox s;
	 JButton addriver,cancel;
	//need to make all the field to global otherwise cant acess them in actionperformed method
	
    AddDriver() {
        setLayout(null);
        //the size of frame and loaction respt tpo screen
        setBounds(300, 160, 920, 650);
        
        
        // // 🌈 Gradient background panel taken from chatgpt for background coplor as gradient
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;

                // choose any 2 colors you like
                Color start = new Color(255, 153, 102);   // peach/orange
                Color end   = new Color(102, 0, 204);     // purple

                GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
      

        gradientPanel.setLayout(null);   // 🔒 absolute positions stay the same
        setContentPane(gradientPanel); 
        //chatgpt ends hereee
        
        
        
      

        
        //changing the color of frame

        
        // for heading of ADD ROOMS
        JLabel driver = new JLabel("Add Driver");
        driver.setFont(new Font("Serif", Font.BOLD, 20)); // corrected font name
        driver.setBounds(340, 20, 150, 70); // slightly wider
        add(driver);
        
        
        
        
        
        // to label name
        JLabel name = new JLabel("Name");
        name.setBounds(50, 175, 150, 30); // slightly wider
        name.setFont(new Font("Serif", Font.ITALIC, 17));
        add(name);
        // creating text field for allowing user to enter roomno
       tfname = new JTextField();
        tfname.setBounds(200, 175, 150, 30);
        add(tfname);
        
        
        
        
        
        // to label for Aageofdriver
        JLabel age = new JLabel("Age");
        age.setBounds(50, 235, 150, 30); // slightly wider
        age.setFont(new Font("Serif", Font.ITALIC, 17));
        add(age);
        
        // creating a textfield to enter ageof driver
        tfage = new JTextField();
        tfage.setBounds(200,235, 150, 30);
        add(tfage);
         
        
        
        

        
        
        
        
        
        // to label for gender
        JLabel cls = new JLabel("Gender");
        cls.setBounds(50, 295, 150, 30); // slightly wider
        cls.setFont(new Font("Serif", Font.ITALIC, 17));
        add(cls);
        // creating a radio for male status
        male=new JRadioButton("Male");
        male.setBounds(50,320,80,40);
        add(male);
        //creating radiobutton for female
        female=new JRadioButton("Female");
        female.setBounds(150,320,80,40);
        add(female);
        //grouping both buttons so only one can be clicked
       ButtonGroup aa=new ButtonGroup();
       aa.add(female);
       aa.add(male);
       
        
        
        
        
        
        
        
        
        
        // to label carcompany
        JLabel car = new JLabel("Company");
       car.setBounds(50,360, 150, 30); // slightly wider
        car.setFont(new Font("Serif", Font.ITALIC, 17));
        add(car);
        // creating text field for allowing user to enter roomno
        tfcompany= new JTextField();
       tfcompany.setBounds(200,360, 150, 30);
        add(tfcompany);
        
        
        
        

    
        
        
        //to label for model of car
        JLabel model= new JLabel("MODEL");
        model.setBounds(50, 420, 150, 30); // slightly wider
        model.setFont(new Font("Serif", Font.ITALIC, 17));
        add(model);
        // creating a fieldtype for  model of company
        tfmodel= new JTextField();
        tfmodel.setBounds(200,420, 150, 30);
         add(tfmodel);
         
         
         
         
         
         
         
         
         
         
         //labelling for availablity of driver
         JLabel available= new JLabel("Avalablity");
         available.setBounds(50, 475, 150, 30); // slightly wider
         available.setFont(new Font("Serif", Font.ITALIC, 17));
         add(available);
         String availablity[]= {"Driver is available","Driver not Available"};
        s=new JComboBox(availablity);
         s.setBounds(200,475,150,30);
         add(s);
         
         
         
         
         
         
                           
  

        
        
        
        //craeting a button for addroom
         addriver=new JButton("AddDriver");
         addriver.setOpaque(true);
         addriver.setForeground(Color.WHITE);
         addriver.setBackground(Color.BLACK);
         addriver.addActionListener(this);
         addriver.setFont(new Font("Serif",Font.BOLD,13));
         addriver.setBounds(80,570,150,30);
         add(addriver);
         
         
       //craeting a button for  cancel
         cancel=new JButton("Cancel");
        cancel.setOpaque(true);
         cancel.setForeground(Color.WHITE);
         cancel.setBackground(Color.BLACK);
         //on clicking cancel it will do work as well to redirect to another frame or give message
         cancel.addActionListener(this);
          cancel.setFont(new Font("Serif",Font.BOLD,13));
          cancel.setBounds(250,570,150,30); // shifted left by 40
          add(cancel);
          
        //creating an image for addingDriver
          
          ImageIcon s=new ImageIcon(ClassLoader.getSystemResource("iconsss/driver1.jpg"));
          //resize the image so it can come inside properly
          Image r=s.getImage().getScaledInstance(490,420,Image.SCALE_DEFAULT);
          //cannot pass image object to JLabel so first pass again to ImageIcon then to JLabel
          ImageIcon t=new ImageIcon(r);
          JLabel u=new JLabel(t);
          u.setBounds(400, 100,490,420);
          add(u);
        setVisible(true); // call at the end
    }

    public static void main(String[] args) {
    	//problem in taking color so added this from chatgpt
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }
        new AddDriver();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	//to see which button was clicked cancel or addrooms
    	if(e.getSource() == addriver) {
    		//creating object to acess the database
    		//the field name in which the values atre rtaken using getText() and table field name should be same otherwise eror
    		try {
    		conn z=new conn();
    		String name=tfname.getText();
    		String age=tfage.getText();
    		String company=tfcompany.getText();
    		String model=tfmodel.getText();
    		String gender=null;
    		if(male.isSelected()) {
    			gender="Male";
    		}
    		else {
    			gender="female";
    		}
    		
    		
    		//to get what selected by user in colbox getSelcted is used which need to be typecasted as it return object
    		String availablity=(String)s.getSelectedItem();
    		String query = "INSERT INTO driver (name, age,company,availablity,model,gender) VALUES ('" 
                    + name + "', '" 
                    + age + "', '" 
                    + company+ "', '" 
                      + availablity+ "', '" 
                    + model+ "', '" 
                    + gender+ "')";
          int rowaffected=z.s.executeUpdate(query);
          if(rowaffected>0) {
        	  JOptionPane.showMessageDialog(null,"Driver added succcesfully");
        	  setVisible(false);
          }
          else {
        	  JOptionPane.showMessageDialog(null,"data not inserted or fill all the fields then submit");
          }

    	}
    		catch (Exception ew) {
    		    ew.printStackTrace();  // shows error in console
    		    JOptionPane.showMessageDialog(null, "Error: " + ew.getMessage()); // shows error popup
    		}

    	}
    	else {
    		setVisible(false);
    		JOptionPane.showMessageDialog(null, "Action Cancelled!");

    	}
       
    }
}
