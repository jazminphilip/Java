/**
* Lead Author(s):
* @author jazmi; student ID
* @author Full name; student ID
* <<Add additional lead authors here>>
*
* Other Contributors:
* Full name; student ID or contact information if not in class
* <<Add additional contributors (mentors, tutors, friends) here, with contact information>>
*
* References:
* Morelli, R., & Walde, R. (2016).
* Java, Java, Java: Object-Oriented Problem Solving
* https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
*
* <<Add more references here>>
*
* Version: 2026-11-11
*/
package src;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;

import javax.swing.*;

import src.Buttons.SaveButton;

import src.Buttons.*; //oohhh my god
import src.Listeners.*;

/**
 * Purpose: The reponsibility of Viewer is ...
 *
 * Viewer is-a ...
 * Viewer is ...
 */
public class Viewer extends JFrame
{
	ArrayList<Particle> list;
	
	PauseButton pauseButton;
	SaveButton saveButton;
	LoadButton loadButton;
	ClearButton clearButton;
	
	JTextField radiusBox;
	JTextField massBox;
	
	ClickListener clicker;
	
	Clock clock;	
	
	public Viewer(ArrayList<Particle> list, Clock clock) {
		this.list = list;
		
		//THIS IS FOR THE OUTSIDE BOX
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Simulation");
		Dimension minSize = new Dimension(1200,800);					
		this.setMinimumSize(minSize);
		
		Dimension size = new Dimension(80, 30);
		
		this.clock = clock;
		
		Panel particlePanel = new Panel(list); //this is what is shown	
		
		JFrame j = new JFrame("Mouse Listener");
		    
		j.setLayout(new BorderLayout());
		    
		JPanel mouse = new JPanel();
		
		clicker = new ClickListener(list, this);
		
		mouse.addMouseListener(clicker);
		
				
		//THIS IS FOR CUSTOMIZING THE PARTICLES
		
		radiusBox = new JTextField();
		massBox = new JTextField();
		
		new TextPrompt("Radius", radiusBox);
		new TextPrompt("Mass", massBox);
		
		clicker.addBoxes(massBox, radiusBox);
		    
		particlePanel.addMouseListener(clicker);
		   
	   
		//THIS IS FOR THE BUTTONS
		
		JPanel buttonPanel = new JPanel();
		    
		pauseButton = new PauseButton(clock);
		
	    saveButton = new SaveButton(list);
	    
	    loadButton = new LoadButton(list);
	    
	    clearButton = new ClearButton(list);
	   	    
	    buttonPanel.setLayout(new FlowLayout());
	    buttonPanel.setOpaque(false);
	    
	    JComponent array[] = {pauseButton, saveButton, loadButton, clearButton, massBox, radiusBox};
	    
	    //superclass for everything
	    for(JComponent component : array) {
	    	component.setMaximumSize(size);
	    	component.setMinimumSize(size);
	    	component.setPreferredSize(size);
	    	buttonPanel.add(component);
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
