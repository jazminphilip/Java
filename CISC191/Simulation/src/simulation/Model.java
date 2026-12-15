package simulation;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import simulation.calculators.*;

public class Model implements ActionListener //TIMER LISTENER
{	
	ArrayList<Particle> list = new ArrayList<>();

	AccelerationCalculator accelerationCalculator;
	CollisionCalculator collisionCalculator;
	
	private Toggler toggler;

	
	public ArrayList<Particle> getList() {
		return list;
	}
	

	
	public void updateState() {
		if(toggler.isPaused() == false) {
				accelerationCalculator.update(toggler.isAcceleratable());
				collisionCalculator.update(toggler.isCollideable());
		}
		viewer.repaint();
	}
	
	private Viewer viewer;
	
	public Model() {
		//number of frames per second
		toggler = new Toggler(this); //i should move this to the model class? no to the pause timer play class thing
		this.viewer = new Viewer(list, toggler);

		
		toggler.start();
		
		accelerationCalculator = new AccelerationCalculator(list);
		collisionCalculator = new CollisionCalculator(list, toggler, viewer);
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
