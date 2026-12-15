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
* Version: 2026-12-02
*/
package simulation;

import javax.swing.Timer;

/**
 * Purpose: The reponsibility of Clock is ...
 *
 * Clock is-a ...
 * Clock is ...
 */
public class Toggler extends Timer
{

	private int fps = 15;
	
	private boolean isPaused = true;
	private boolean allowCollisions = true;
	private boolean allowAccelerations = true;
	
	public Toggler(Model model) {
		super(15, model);

	}
	
	public void toggleTimer() {
		if(isPaused == true) {
			isPaused = false;
		}
		else {
			isPaused = true;
		}
	}
	
	public void toggleCollisions() {
		if(allowCollisions == true) {
			allowCollisions = false;
		}
		else {
			allowCollisions = true;
		}
	}
	
	public void toggleAccelerations() {
		if(allowAccelerations == true) {
			allowAccelerations = false;
		}
		else {
			allowAccelerations = true;
		}
	}
	
	public boolean isPaused() {
		return isPaused;
	}
	
	public boolean isCollideable() {
		return allowCollisions;
	}
	
	public boolean isAcceleratable() {
		return allowAccelerations;
	}
	
	public int getFPS() {
		return fps;
	}
	
	public void pause() {
		this.stop();
	}
}
