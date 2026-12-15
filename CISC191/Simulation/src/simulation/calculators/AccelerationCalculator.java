package simulation.calculators;

import java.util.ArrayList;

import simulation.Particle;
import simulation.VectorObject;

/**
 * Purpose: The reponsibility of AccelerationModel is ...
 *
 * AccelerationModel is-a ...
 * AccelerationModel is ...
 */
public class AccelerationCalculator
{
	private final double gravitationalConstant = 100;
	private final ArrayList<Particle> list; //this is a reference 
	
	public AccelerationCalculator(ArrayList<Particle> list) {
		this.list = list;
	}
	
	public void update(boolean accelerate) {
		if(accelerate == true) {
			for(Particle p1 : list) {
				p1.setAcceleration(new VectorObject());
				for(Particle p2 : list) {
					if(p1 != p2) {
						
						VectorObject force = getForce(p1,p2); //WHY IS THIS A PROBLEM!??!?!?! ohhhhh i forget to divide by mass
						p1.setAcceleration(VectorObject.add(p1.getAcceleration(), force.scale(1 / p1.getMass())));					
						
						}
					}
				}
			}
		}
	
	public VectorObject getForce(Particle p1, Particle p2) {
		
		VectorObject direction = new VectorObject(getDistanceVector(p1, p2));
		
		double r = direction.getMagnitude();
		
		direction = direction.getUnit();
		
		double magnitude = p1.getMass() * p2.getMass() * gravitationalConstant / (r * (r + 10));
		
		return direction.getUnit().scale(magnitude);
	}
	
	public VectorObject getDistanceVector(Particle p1, Particle p2) {
		VectorObject v1 = new VectorObject(p1.getPosition());
		VectorObject v2 = new VectorObject(p2.getPosition()); 
		
		VectorObject output = VectorObject.add(v1.scale(-1), v2);
		
		return output;
	}
}
