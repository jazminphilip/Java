package simulation;

import java.awt.*;
import java.util.ArrayList;


import javax.swing.*;

import simulation.buttons.*;
import simulation.listeners.*;


public class Viewer extends JFrame
{
	ArrayList<Particle> list;
	
	PauseButton pauseButton;
	SaveButton saveButton;
	LoadButton loadButton;
	ClearButton clearButton;
	
	JTextField radiusBox;
	JTextField massBox;
	JTextField velocityBox;
	
	JCheckBox toggleCollision;
	JCheckBox toggleAcceleration;
	
	ClickListener clicker;
	
	Toggler toggler;	
	
	public Viewer(ArrayList<Particle> list, Toggler toggler) {
		this.list = list;
		
		//THIS IS FOR THE OUTSIDE BOX
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Simulation");
		Dimension minSize = new Dimension(1200,800);					
		this.setMinimumSize(minSize);
		
		
		this.toggler = toggler;
		
		Panel particlePanel = new Panel(list); //this is what is shown	
		
		JFrame j = new JFrame("Mouse Listener");
		    
		j.setLayout(new BorderLayout());
		    
		JPanel mouse = new JPanel();
		
		clicker = new ClickListener(list);
		
		mouse.addMouseListener(clicker);
		
				
		//THIS IS FOR CUSTOMIZING THE PARTICLES
		
		radiusBox = new JTextField();
		massBox = new JTextField();
		velocityBox = new JTextField();
		
		clicker.addBoxes(massBox, radiusBox, velocityBox);
		    
		particlePanel.addMouseListener(clicker);
		   
	   
		//THIS IS FOR THE BUTTONS
		
		JPanel buttonPanel = new JPanel();
		    
		pauseButton = new PauseButton(toggler);
		
	    saveButton = new SaveButton(list);
	    
	    loadButton = new LoadButton(list);
	    
	    clearButton = new ClearButton(list);
	    
	    //THIS IS FOR TOGGLEABLE SYSTEM THINGS
	    toggleCollision = new JCheckBox("Enable Collisions", true);
	    toggleCollision.addActionListener(new CollisionListener(toggler));
	    
	    toggleAcceleration = new JCheckBox("Enable Acceleration", true);
	    toggleAcceleration.addActionListener(new AcclerationListener(toggler));
	   	    
	    buttonPanel.setLayout(new FlowLayout());
	    buttonPanel.setOpaque(false);
	    
	    JComponent buttons[] = {pauseButton, saveButton, loadButton, clearButton};
	    JComponent boxes[] = {massBox, radiusBox, velocityBox};
	    JComponent toggles[] = {toggleCollision, toggleAcceleration};
	    
	    
	    //THIS IS FOR ALLOWING COLLISIONS AND ACCELERATIONS
	    
	    //superclass for everything
	    
	    Dimension size = new Dimension(80, 30);
	    
	    //these are handled by the button classes
	    for(JComponent button : buttons) {
	    	button.setMaximumSize(size);
	    	button.setMinimumSize(size);
	    	button.setPreferredSize(size);
	    	buttonPanel.add(button);
	    }
	    
	    //these are handles by the click handler
	    for(JComponent box : boxes) {
	    	box.setMaximumSize(size);
	    	box.setMinimumSize(size);
	    	box.setPreferredSize(size);
	    	buttonPanel.add(box);
	    }
	    
	    //this is handled by the respective listeners and toggler
	    for(JComponent toggle : toggles) {
	    	buttonPanel.add(toggle);
	    }
	    
	    
	    
	    
	    //THIS IS WHERE I ADD EVERYTHING TO THE PANEL SO IT CAN BE SEEN	    
	    
	    particlePanel.add(buttonPanel, BorderLayout.EAST);

	    add(particlePanel, BorderLayout.CENTER);
	    
	    setVisible(true);
	}
	
	
	public void setList(ArrayList<Particle> list) {
		this.list = list;
	}
	
	

}
