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
package src;

import javax.swing.Timer;

/**
 * Purpose: The reponsibility of Clock is ...
 *
 * Clock is-a ...
 * Clock is ...
 */
public class Clock extends Timer
{
	private Model model;
	private int fps;
	
	private boolean isPaused = true;
	
	public Clock(int fps, Model model) {
		super(fps, model);
		this.model = model;
		this.fps = fps;
	}
	
	public void toggleState() {
		if(isPaused == true) {
			isPaused = false;
		}
		else {
			isPaused = true;
		}
	}
	
	public boolean isPaused() {
		return isPaused;
	}
	
	public int getFPS() {
		return fps;
	}
	
	public void pause() {
		this.stop();
	}
}
