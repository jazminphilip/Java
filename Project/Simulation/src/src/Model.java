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

import src.Calculators.AccelerationCalculator;
import src.Calculators.CollisionCalculator;

/**
 * Purpose: The reponsibility of Model is ...
 *
 * Model is-a ...
 * Model is ...
 */
public class Model implements ActionListener //TIMER LISTENER
{	
	ArrayList<Particle> list = new ArrayList<>();

	AccelerationCalculator accelerationCalculator;
	CollisionCalculator collisionCalculator;
	
	private Toggler clock;

	
	public ArrayList<Particle> getList() {
		return list;
	}
	

	
	public void updateState() {
		if(clock.isPaused() == false) {
				accelerationCalculator.update(clock.isAcceleratable());
				collisionCalculator.update(clock.isCollideable());
		}
		viewer.repaint();
	}
	
	private Viewer viewer;
	
	public Model() {
		//number of frames per second
		clock = new Toggler(this); //i should move this to the model class? no to the pause timer play class thing
		this.viewer = new Viewer(list, clock);

		
		clock.start();
		
		accelerationCalculator = new AccelerationCalculator(list);
		collisionCalculator = new CollisionCalculator(list, clock, viewer);
	}
	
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
