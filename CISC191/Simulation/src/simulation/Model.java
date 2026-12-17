package simulation;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import simulation.calculators.*;


/**
 * Holds the data shared by the calculators, viewer and toggler, and updates
 * the particles and screen on every timer tick.
 *
 * IS-A: ActionListener
 * HAS-A: AccelerationCalculator, CollisionCalculator, Toggler, Viewer,
 * ArrayList of many Particles
 *
 * @author Philip Jazmin
 */
public class Model implements ActionListener
{	
	//HAS-A Fields
	private ArrayList<Particle> list = new ArrayList<>();
	private AccelerationCalculator accelerationCalculator;
	private CollisionCalculator collisionCalculator;
	private Toggler toggler;
	private Viewer viewer;

	
	/**
	 * Gets the particles in the simulation.
	 *
	 * @return the shared list of particles
	 */
	public ArrayList<Particle> getList() {
		return list;
	}
	

	/**
	 * Advances the simulation one step (unless paused) and repaints the viewer.
	 */
	public void updateState() {
		if(toggler.isPaused() == false) {
				accelerationCalculator.update(list, toggler.isAcceleratable());
				collisionCalculator.update(list, toggler.isCollideable(), toggler.isTrailable(), viewer.getContentPane().getHeight(), viewer.getContentPane().getWidth(), toggler.getFPS());
		}
		viewer.repaint();
	}
	
	/**
	 * Creates the toggler, viewer and calculators and starts the timer.
	 * The simulation begins paused.
	 */
	public Model() {
		toggler = new Toggler(this); 
		this.viewer = new Viewer(list, toggler);
		
		toggler.start();
		
		accelerationCalculator = new AccelerationCalculator();
		collisionCalculator = new CollisionCalculator();
	}
	
	/**
	 * Updates the state on every timer tick.
	 *
	 * @param e the event fired by the timer
	 */
	@Override
	public void actionPerformed(ActionEvent e)
	{
		//on every frame update the state
		updateState(); 
	}
	
	/**
	 * Starts the simulation.
	 *
	 * @param args not used
	 */
	public static void main(String[] args)
	{
		new Model();
	}
	
}
