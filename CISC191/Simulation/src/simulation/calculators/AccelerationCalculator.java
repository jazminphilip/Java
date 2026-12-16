package simulation.calculators;

import java.util.ArrayList;

import simulation.Particle;
import simulation.VectorObject;

/**
 * Calculates the gravity-like acceleration between particles.
 *
 * IS-A: Object
 * HAS-A: no object fields, only the gravitational constant
 *
 * @author Philip Jazmin
 */
public class AccelerationCalculator
{
	private final double gravitationalConstant = 100;
	
	/**
	 * Creates the calculator.
	 */
	public AccelerationCalculator() {
	}
	
	/**
	 * Recalculates every particle's acceleration.
	 *
	 * @param list the particles to update
	 * @param accelerate if false, accelerations are left unchanged
	 */
	public void update(ArrayList<Particle> list, boolean accelerate) {
		if(accelerate == true) {
			for(Particle p1 : list) {
				p1.setAcceleration(new VectorObject());
				for(Particle p2 : list) {
					if(p1 != p2 && p1.getPosition() != p2.getPosition()) {
					
						try {
						VectorObject force = getForce(p1,p2); //WHY IS THIS A PROBLEM!??!?!?! ohhhhh i forget to divide by mass
						
						double scaleFactor = 1 / p1.getMass();
						
						p1.setAcceleration(VectorObject.add(p1.getAcceleration(), force.scale(scaleFactor)));

						
						}
						catch(Exception e) {
							
						}
						
						}
					}
				}
			}
		}

	/**
	 * Calculates the pull on p1 from p2.
	 *
	 * @param p1 the particle being pulled
	 * @param p2 the particle pulling
	 * @return the force vector pointing from p1 to p2
	 */
	public VectorObject getForce(Particle p1, Particle p2){
		
		VectorObject distance = new VectorObject(getDistanceVector(p1, p2));
		if (distance.getx() == 0 && distance.gety() == 0) {
			return new VectorObject(0, 0);   // if they are in the same spot, no change
		}
		
		
		
		VectorObject direction = new VectorObject(getDistanceVector(p1, p2));
		
		double r = direction.getMagnitude();
	
			direction = direction.getUnit();
		
			double magnitude = p1.getMass() * p2.getMass() * gravitationalConstant / (r * r + 10);
		
			
			return direction.getUnit().scale(magnitude);
		}
	
	
	/**
	 * Gets the vector from p1 to p2.
	 *
	 * @param p1 the starting particle
	 * @param p2 the ending particle
	 * @return p2's position minus p1's position
	 */
	public VectorObject getDistanceVector(Particle p1, Particle p2) {
		VectorObject v1 = new VectorObject(p1.getPosition());
		VectorObject v2 = new VectorObject(p2.getPosition()); 
		
		VectorObject output = VectorObject.add(v1.scale(-1), v2);
		
		return output;
	}
}
