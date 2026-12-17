package simulation;

import javax.swing.Timer;

/**
 * The simulation clock. It also tracks the paused, collision and
 * acceleration settings.
 *
 * IS-A: Timer (javax.swing)
 * HAS-A: no object fields of its own, only settings (it passes a Model to Timer
 * as the listener)
 *
 * @author Philip Jazmin
 */
public class Toggler extends Timer
{

	private int fps = 10;
	
	private boolean isPaused = true;
	private boolean allowCollisions = true;
	private boolean allowAccelerations = true;
	private boolean allowTrails = true;
	
	/**
	 * Creates a paused timer that ticks every 10 milliseconds.
	 *
	 * @param model the listener notified on each tick
	 */
	public Toggler(Model model) {
		super(10, model);

	}
	
	/**
	 * Switches between paused and running.
	 */
	public void toggleTimer() {
		if(isPaused == true) {
			isPaused = false;
		}
		else {
			isPaused = true;
		}
	}
	
	/**
	 * Turns particle collisions on or off.
	 */
	public void toggleCollisions() {
		if(allowCollisions == true) {
			allowCollisions = false;
		}
		else {
			allowCollisions = true;
		}
	}
	
	/**
	 * Turns gravitational acceleration on or off.
	 */
	public void toggleAccelerations() {
		if(allowAccelerations == true) {
			allowAccelerations = false;
		}
		else {
			allowAccelerations = true;
		}
	}
	
	public void toggleTrails() {
		if(allowTrails == true) {
			allowTrails = false;
		}
		else {
			allowTrails = true;
		}
	}
	/**
	 * Checks whether the simulation is paused.
	 *
	 * @return true if paused
	 */
	public boolean isPaused() {
		return isPaused;
	}
	
	/**
	 * Checks whether collisions are on.
	 *
	 * @return true if particles can collide
	 */
	public boolean isCollideable() {
		return allowCollisions;
	}
	
	/**
	 * Checks whether acceleration is on.
	 *
	 * @return true if gravity is applied
	 */
	public boolean isAcceleratable() {
		return allowAccelerations;
	}
	
	public boolean isTrailable() {
		return allowTrails;
	}
	
	/**
	 * Gets the frame rate used to calculate the physics time step.
	 *
	 * @return the frames per second value
	 */
	public int getFPS() {
		return fps;
	}
	
	
	/**
	 * Stops the timer.
	 */
	public void pause() {
		this.stop();
	}
}
