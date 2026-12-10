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
	ClickListener clicker;
	
	Clock clock;	
	
	public Viewer(ArrayList<Particle> list, Clock clock) {
		this.list = list;
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("box");
		Dimension minSize = new Dimension(500,300);					
		setMinimumSize(minSize);
		
		this.clock = clock;
		
		Panel particlePanel = new Panel(list); //this is what is shown	
		
		JFrame j = new JFrame("Mouse Listener");
		    
		j.setLayout(new BorderLayout());
		    
		JPanel mouse = new JPanel();
		    
		clicker = new ClickListener(list, this);
		mouse.addMouseListener(clicker);
		    
		particlePanel.addMouseListener(clicker);
		    
		
		
		    
		    
		
		JPanel buttonPanel = new JPanel();
		    
		pauseButton = new PauseButton("Pause", new PauseListener(clock));
		
	    saveButton = new SaveButton(" Save ");
	    saveButton.addActionListener(new SaveListener(list));
	    
	    File file = new File("src//src//Scenarios", "scenario" + ".txt"); // change this later
	    loadButton = new LoadButton(" Load ", new LoadListener(list, this, file));
	    
	    buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
	    buttonPanel.setOpaque(false);
	    
	    buttonPanel.add(saveButton);
	    buttonPanel.add(pauseButton);
	    buttonPanel.add(loadButton);
	   
	    particlePanel.setLayout(new BorderLayout());
	    particlePanel.add(buttonPanel, BorderLayout.EAST);

	    add(particlePanel, BorderLayout.CENTER);
	    
	    setVisible(true);
	}
	
	
	public void setList(ArrayList<Particle> list) {
		this.list = list;
	}
	


}
