package simulation;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import simulation.calculators.*;


/*
 * Author: 
 * Philip Jazmin
 * 
 * Purpose: 
 * The purpose of Model is to reconcile shared fields between Calculators, Viewer,
 * and Toggler and to update the viewer so that particles are shown
 * 
 * IS-A: 
 * ActionListener
 * 
 * HAS-A: 
 * AccelerationCalculator, CollisionCalculator, Toggler, ArrayList with many Particles
 * 
 */
public class Model implements ActionListener
{	
	//HAS-A Fields
	private ArrayList<Particle> list = new ArrayList<>();
	private AccelerationCalculator accelerationCalculator;
	private CollisionCalculator collisionCalculator;
	private Toggler toggler;
	private Viewer viewer;

	
	//Constructor
	public ArrayList<Particle> getList() {
		return list;
	}
	

	/**
	 * 
	 */
	public void updateState() {
		if(toggler.isPaused() == false) {
				accelerationCalculator.update(list, toggler.isAcceleratable());
				collisionCalculator.update(list, toggler.isCollideable(), viewer.getHeight(), viewer.getWidth(), toggler.getFPS());
		}
		viewer.repaint();
	}
	
	public Model() {
		toggler = new Toggler(this); 
		this.viewer = new Viewer(list, toggler);
		
		toggler.start();
		
		accelerationCalculator = new AccelerationCalculator();
		collisionCalculator = new CollisionCalculator();
	}
	
	@Override
	public void actionPerformed(ActionEvent e)
	{
		//on every frame update the state
		updateState(); 
	}
	
	public static void main(String[] args)
	{
		new Model();
	}
	
}
