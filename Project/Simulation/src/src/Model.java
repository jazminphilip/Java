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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

import javax.swing.Timer;

import src.Calculators.AccelerationCalculator;
import src.Calculators.CollisionCalculator;
import src.Calculators.ListCalculator;

/**
 * Purpose: The reponsibility of Model is ...
 *
 * Model is-a ...
 * Model is ...
 */
public class Model implements ActionListener //TIMER LISTENER
{	
	public ArrayList<Particle> getList() {
		return list;
	}
	
	public void updateState() {
		if(((Clock) clock).isPaused() == false) {
			accelerationCalculator.update();
			collisionCalculator.update();
		}
		viewer.repaint();
	}
	
	public void togglePaused() {
		if(isPaused == true) {
			isPaused = false;
		}
		else {
			isPaused = true;
		}
	} 
	
	private Viewer viewer;
	
	public Model() {
		int time = 15; //number of frames per second
		clock = new Clock(time, this); //i should move this to the model class? no to the pause timer play class thing
		this.viewer = new Viewer(list, (Clock) clock);
		viewer.setList(list);
		
		clock.start();
		
		accelerationCalculator = new AccelerationCalculator(list);
		collisionCalculator = new CollisionCalculator(list, (Clock) clock, viewer);
		listCalculator = new ListCalculator(list);
		
		//listCalculator.center(this, viewer, 500, 500, 300);
		//listCalculator.center(this, viewer, 900, 600, 100);
		//listCalculator.center(this, viewer, 600, 800, 100);
		
		//OHHHH MY GOD IT WORKS!!!!!
	}
	
	ArrayList<Particle> list = new ArrayList<>();
	ListCalculator listCalculator;
	AccelerationCalculator accelerationCalculator;
	CollisionCalculator collisionCalculator;
	private Timer clock;
	private boolean isPaused = false;
	
	@Override
	public void actionPerformed(ActionEvent e)
	{
		updateState(); 
	}
	
	public static void main(String[] args)
	{
		new Model();
	}
	
}
