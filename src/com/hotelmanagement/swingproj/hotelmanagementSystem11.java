package com.hotelmanagement.swingproj;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public  class hotelmanagementSystem11 extends JFrame implements ActionListener{

    hotelmanagementSystem11() {
        setSize(1366, 565);
        setLocation(100, 100);
        //only set size based on the screen or respt to screen
        //default layouut is border with center but here if i only need klayout acc to my 
        //choice i have to use null as default
        setLayout(null);
 

        // Load image
        ImageIcon i1 = new ImageIcon(getClass().getResource("/iconsss/first.jpg"));
        JLabel image = new JLabel(i1);
        //also accepts object but mainly used for writing text to frame
        image.setBounds(0,0,1366,565);
        //set acc or respt to frame 
       
        

        // Add image to frame
        add(image);
        
        //this will be used to add text to frame 
        //whatever you wanna write to frame used this
        //jlabel is responsible for writing text to frame but you 
        //also have to use add to add compoment tp frame 
        
        JLabel text=new JLabel("Samyak's Hotel MAnagement");
        text.setBounds(20,430,1000,90);
        text.setForeground(Color.WHITE);
        //aws class need to imported for the above features
        text.setFont(new Font("seriff",Font.PLAIN,50));
        image.add(text);
        //if you justr write add(text) it will add text and overlap by frame so not visisble
        //so if need visisble just add image.add());
        
        //just creating a button to take us to next page or redirect us
        JButton next=new JButton("Next");
        next.setBackground(Color.PINK);
        next.setBounds(1150,450,150,50);
        next.addActionListener(this);
        image.add(next);
   
        setVisible(true); // call visible after adding components
        while(true) {
        	//so remove visblity of text
        	text.setVisible(false);
        	try {
        		//sleep for 500 s
        		Thread.sleep(500);
        		//a thread methid to sleep or stop exce of methhod for specific time
        	}catch(Exception e) {
        		e.printStackTrace();
        		//printing erorn if occurence is thre
        	}

        	text.setVisible(true);
        	//show visiblity for 500 milisec
        	//just after that again while check condition 
        	try {
        		Thread.sleep(500);
        		//a thread methid to sleep or stop exce of methhod for specific time
        	}catch(Exception e) {
        		e.printStackTrace();
        		//printing erorn if occurence is thre
        	}
        	
        }
        
        
    }
    public void actionPerformed(ActionEvent ae) {
    	setVisible(false);
    	new Login();
    	
    }


    public static void main(String[] args) {
        new hotelmanagementSystem11();
    }
}
