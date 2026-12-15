package simulation;

import javax.swing.Timer;

/**
 * Purpose: The reponsibility of toggler is ...
 *
 * toggler is-a ...
 * toggler is ...
 */
public class Toggler extends Timer
{

	private int fps = 10;
	
	private boolean isPaused = true;
	private boolean allowCollisions = true;
	private boolean allowAccelerations = true;
	
	public Toggler(Model model) {
		super(10, model);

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
