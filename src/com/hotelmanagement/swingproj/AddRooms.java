 package com.hotelmanagement.swingproj;
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;
import java.awt.GradientPaint;
import java.sql.*;



public class AddRooms extends JFrame implements ActionListener {
	JTextField roomno1,price1;
	 JComboBox cbjob1,clean ,bedty;
	 JButton addrooms,cancel;
	//need to make all the field to global otherwise cant acess them in actionperformed method
	
    AddRooms() {
        setLayout(null);
        //the size of frame and loaction respt tpo screen
        setBounds(300, 200, 850, 600);
        
        
        JPanel gradientPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;  // cast Graphics to Graphics2D

                Color start = new Color(255, 153, 102);
                Color end   = new Color(102, 0, 204);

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
        JLabel room = new JLabel("Add Rooms");
        room.setFont(new Font("Serif", Font.BOLD, 20)); // corrected font name
        room.setBounds(340, 20, 150, 70); // slightly wider
        add(room);
        
        
        
        
        
        // to label roomno
        JLabel roomno = new JLabel("Room Number");
        roomno.setBounds(50, 175, 150, 30); // slightly wider
        roomno.setFont(new Font("Serif", Font.ITALIC, 17));
        add(roomno);
        // creating text field for allowing user to enter roomno
       roomno1 = new JTextField();
        roomno1.setBounds(200, 175, 150, 30);
        add(roomno1);
        
        
        
        
        
        // to label for Availability
        JLabel available = new JLabel("Availability");
        available.setBounds(50, 235, 150, 30); // slightly wider
        available.setFont(new Font("Serif", Font.ITALIC, 17));
        add(available);
        // creating a combobox for Availability
        String str[] = {"Available", "Not Available"}; // fixed typo
        cbjob1 = new JComboBox(str);
        cbjob1.setOpaque(true);//not allowing me to change color as using opaque means we give this color more prority then
        //background frame color
        cbjob1.setFont(new Font("Serif", Font.ITALIC, 15)); // corrected font
        cbjob1.setBackground(Color.WHITE);//background color
        cbjob1.setForeground(Color.RED);//text ko color karne ke liye
        cbjob1.setBounds(200, 235, 150, 30);//from x,from y,length----,width|
        add(cbjob1);
        
        
        

        
        
        
        
        
        // to label for Cleaning Status
        JLabel cls = new JLabel("Cleaning Status");
        cls.setBounds(50, 295, 150, 30); // slightly wider
        cls.setFont(new Font("Serif", Font.ITALIC, 17));
        add(cls);
        // creating a combobox for cleaning status
        String abc[] = {"Cleaned", "Dirty"};
        clean = new JComboBox(abc);
        clean.setOpaque(true); // makes the combo box opaque
        clean.setFont(new Font("Serif", Font.ITALIC, 15)); // corrected font
        clean.setBackground(Color.WHITE);
        clean.setForeground(Color.RED);
        clean.setBounds(200, 295, 150, 30);
        add(clean);
        
        
        
        
        
        
        // to label price
        JLabel price = new JLabel("Price");
        price.setBounds(50,355, 150, 30); // slightly wider
        price.setFont(new Font("Serif", Font.ITALIC, 17));
        add(price);
        // creating text field for allowing user to enter roomno
        price1 = new JTextField();
        price1.setBounds(200,355, 150, 30);
        add(price1);

    
        
        
        //to label for Bed Type
        JLabel bed= new JLabel("Bed Type");
        bed.setBounds(50, 415, 150, 30); // slightly wider
        bed.setFont(new Font("Serif", Font.ITALIC, 17));
        add(bed);
        // creating a combobox for  bed type
        String def[] = {"single bed", "Double bed"};
        bedty = new JComboBox(def);
        bedty .setOpaque(true); // makes the combo box opaque
        bedty .setFont(new Font("Serif", Font.ITALIC, 15)); // corrected font
        bedty.setBackground(Color.WHITE);
        bedty.setForeground(Color.RED);
        bedty.setBounds(200,415, 150, 30);
        add(bedty);
        
        
        
        //craeting a button for addroom
         addrooms=new JButton("AddRoom");
        addrooms.setOpaque(true);
        addrooms.setForeground(Color.WHITE);
        addrooms.setBackground(Color.BLACK);
        addrooms.addActionListener(this);//redirecting us to action performed method
         addrooms.setFont(new Font("Serif",Font.BOLD,13));
         addrooms.setBounds(20,490,150,30);
         add(addrooms);
         
         
       //craeting a button for  cancel
         cancel=new JButton("Cancel");
        cancel.setOpaque(true);
         cancel.setForeground(Color.WHITE);
         cancel.setBackground(Color.BLACK);
         //on clicking cancel it will do work as well to redirect to another frame or give message
         cancel.addActionListener(this);
          cancel.setFont(new Font("Serif",Font.BOLD,13));
          cancel.setBounds(215,490,150,30); // shifted left by 40
          add(cancel);
          
        //creating an image for addingrooms
          
          ImageIcon s=new ImageIcon(ClassLoader.getSystemResource("iconsss/roombed.jpg"));
          //resize the image so it can come inside properly
          Image r=s.getImage().getScaledInstance(430,410,Image.SCALE_DEFAULT);
          //cannot pass image object to JLabel so first pass again to ImageIcon then to JLabel
          ImageIcon t=new ImageIcon(r);
          JLabel u=new JLabel(t);
          u.setBounds(400, 100,430,410);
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
        new AddRooms();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
    	//to see which button was clicked cancel or addrooms
    	if(e.getSource() == addrooms) {
    		//if addroms was clicked
    	
    		//creating object to acess the database
    		try {
    		conn m=new conn();
    		String roomno=roomno1.getText();
    		String availablity=(String)cbjob1.getSelectedItem();
    		//to get what selected by user in colbox getSelcted is used which need to be typecasted as it return object
    		String cleaningstatus=(String)clean.getSelectedItem();
    		String price=price1.getText();
    		String bedtype=(String)bedty.getSelectedItem();
    		String query = "INSERT INTO addrooms (roomno, availablity, cleaningstatus, price, bedtype) VALUES ('" 
                    + roomno + "', '" 
                    + availablity + "', '" 
                    + cleaningstatus + "', '" 
                    + price + "', '" 
                    + bedtype + "')";
          int rowaffected=m.s.executeUpdate(query);
          if(rowaffected>0) {
        	  JOptionPane.showMessageDialog(null,"rooms added succcesfully");
        	  //just to show a message 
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
