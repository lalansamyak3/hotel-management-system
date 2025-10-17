package com.hotelmanagement.swingproj;
import java.awt.Color;
import java.awt.Image;
import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
public class DashBoard extends JFrame implements ActionListener{
	DashBoard(){
		//creating a frame of size given below
		setBounds(0,0,1550,1000);
		//setting the layout as null means we will have to set layout using 
		//setbounds(from x,from y,length,width)
		setLayout(null);
		//responsible for adding image 
		ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("iconsss/pic.jpg"));
		//resize the image size with respt to frame size
		Image i2=i1.getImage().getScaledInstance(1550, 1000,Image.SCALE_DEFAULT);
		//again we need to use image icon we cannot us eimage object directly will give eror
		
		ImageIcon i3=new ImageIcon(i2);
		JLabel image=new JLabel(i3);
		//setiing the configuration of image
		image.setBounds(0,0,1550,1000);
		//adding componrnt to framere
		add(image);
		
		//just adding title 
		JLabel r=new JLabel("SAM'S GROUP WELCOMES YOU..");
		r.setBackground(Color.blue);//for backgroundcolor
		r.setForeground(Color.BLACK);//for text color
		//setbounds set image form setBounds(from left,from top,length,width)
		r.setBounds(525, 20, 500, 50);
		r.setFont(new Font("Serif", Font.ITALIC, 30));
		image.add(r);
		
		//creting a menubar and putting it on the image using image.add()
		JMenuBar ab=new JMenuBar();
		ab.setBounds(0,0,1550,30);
		//adding menubar to frameor image
		image.add(ab);
		
		
		//creating a menu to add it to menubar
		JMenu hotel=new JMenu("hotel management");
		hotel.setOpaque(true);
		//we need opaque so it allow the color chaneg for menu as well as we need 
		//seeklookandfeel too otherwise it wont allow you
		hotel.setFont(new Font("Serif", Font.ITALIC, 20));
		hotel.setBackground(Color.RED);
		hotel.setForeground(Color.BLACK);
		//adding menu to menu bar
		ab.add(hotel);
		 
		JMenuItem reception=new JMenuItem("Reception");
		reception.setOpaque(true);
		reception.addActionListener(this);
		reception.setFont(new Font("seriff",Font.ITALIC,20));
		reception.setBackground(Color.orange);
		reception.setForeground(Color.BLACK);
		//when the person click this then recption should be opened so redirect to actionperformed
		reception.addActionListener(this);
		hotel.add(reception);
		//we add menu to image or frame then menu are added to menubar then we added menuitem to menu .
		/*so when we click on menu it will show multiple  menuitems so basically when we click on this menuitem it will redirect
		 us each menuitem will have object.actionlistner(this) and for performing redirect or action we needed and
		 as soon as we click one of them it will use getActionCommand().equals("AddEmployee")
		 and compare with the tect not with the object and whichver menuitem is clicked that if will be excecuted and constr
		 uctor for that class will be exceecuted
		 
		 
		 
		 */
		
		
		JMenu admin=new JMenu(" Admin ");
		admin.setOpaque(true);
		admin.setFont(new Font("seriff",Font.ITALIC,20));
		admin.setBackground(Color.PINK);
		admin.setForeground(Color.BLACK);
		//adding menu to menubar
		ab.add(admin);
		
		JMenuItem addrooms = new JMenuItem("AddRooms");
		addrooms.setOpaque(true);
		addrooms.setFont(new Font("Serif", Font.ITALIC, 20));
		addrooms.setBackground(Color.GREEN);
		addrooms.setForeground(Color.BLACK);
		addrooms.addActionListener(this);
		admin.add(addrooms);

		JMenuItem addEmployee = new JMenuItem("AddEmployee");
		addEmployee.setOpaque(true);
		addEmployee.setFont(new Font("Serif", Font.ITALIC, 20));
		addEmployee.setBackground(Color.PINK);
		addEmployee.setForeground(Color.BLACK);
		addEmployee.addActionListener(this);
		admin.add(addEmployee);

		JMenuItem addDriver = new JMenuItem("AddDrivers");
		addDriver.setOpaque(true);
		addDriver.setFont(new Font("Serif", Font.ITALIC, 20));
		addDriver.setBackground(Color.blue);
		addDriver.setForeground(Color.BLACK);
		addDriver.addActionListener(this);
		admin.add(addDriver);

		setVisible(true);
		//we need action performed as dashboard contains addemployee,addrooms etc menu in menu bar which on clicking will
		//invoked by constructor
		
		
	}
	public void actionPerformed(ActionEvent w) {
		//whenver user clicks addemployee ,addrooms,addriver these are menuitems not buttons so to detect which one was
		//clicked we need getActionCommand if these were button and we needded to detrect which is clicked we would have used 
		//getSource() getsouce is used for button and we use == here and also we comapare with the object 
		//but for menu item we use getActionCommand also use equals ,and compare it not with object but with text or 
		//whatever labelled for that field 
		if(w.getActionCommand().equals("AddRooms")) {
		
			new AddRooms();
			
		}
		if(w.getActionCommand().equals("AddEmployee")) {
			
			new AddEmployee();
			
		}
		if(w.getActionCommand().equals("AddDrivers")){
		new AddDriver();
		
		}
		if(w.getActionCommand().equals("Reception")) {
			new Reception();
		}
		
		
	}
	
	public static void main(String[]args) {
		 try {
		        UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		new DashBoard();
	}
	

}
