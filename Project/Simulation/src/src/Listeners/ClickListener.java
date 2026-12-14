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
* Version: 2026-12-09
*/
package src.Listeners;

import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JTextField;

import src.Particle;
import src.Viewer;

/**
 * Purpose: The reponsibility of MouseListener is ...
 *
 * MouseListener is-a ...
 * MouseListener is ...
 */
public class ClickListener implements MouseListener
{
	private ArrayList<Particle> list;
	
	private Double radius = 10.0;
	private Double mass = 10.0;
	
	private JTextField massBox = null;
	private JTextField radiusBox = null;
	
	
	public ClickListener(ArrayList<Particle> list, Viewer viewer) {
		this.list = list;
	}
	
	public void addBoxes(JTextField massBox, JTextField radiusBox) {
		this.massBox = massBox;
		
		this.radiusBox = radiusBox;

	}

	
	@Override
	public void mouseClicked(MouseEvent click)
	{		
		 
		//THIS IS FOR PARTICLE CHANGES
		try {
			mass = Double.parseDouble(massBox.getText());
		}
		catch(Exception e) {
			massBox.setText(mass.toString());
		}
		
		try {
			radius = Double.parseDouble(radiusBox.getText());
		}
		catch(Exception e) {
			radiusBox.setText(radius.toString());
		}
		
		
	}

	@Override
	public void mousePressed(MouseEvent e)
	{
		
		
	}

	@Override
	public void mouseReleased(MouseEvent e)
	{
		Particle p = new Particle();
		int x = e.getX();
		int y = e.getY();
		p.setPosition(x,y);
		
		p.setRadius(radius.intValue());
		p.setMass(mass);
		
		list.add(p);
		
	}

	@Override
	public void mouseEntered(MouseEvent e)
	{
		
	}

	@Override
	public void mouseExited(MouseEvent e)
	{
		// TODO Auto-generated method stub
		
	}
	
}
