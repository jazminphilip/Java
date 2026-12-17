package simulation;

import java.util.LinkedList;
import java.util.Queue;

/**
 * One body in the simulation, with its motion, mass and size.
 *
 * IS-A: Object
 * HAS-A: three VectorObjects (position, velocity, acceleration)
 *
 * @author Philip Jazmin
 */
public class Particle 
{
	private VectorObject position;
	private VectorObject velocity;
	private VectorObject acceleration;
	private boolean updateable = true;
	
	private Queue<VectorObject> trail = new LinkedList<VectorObject>();
	
	private double mass = 10;
	private int radius = 10;
	
	/**
	 * Creates a particle at rest at (0, 0) with mass 10 and radius 10.
	 */
	public Particle() {
		this.position = new VectorObject();
		this.velocity = new VectorObject();
		this.acceleration = new VectorObject();
	}
	
	//SET METHODS
	/**
	 * Sets the position from its components.
	 *
	 * @param x the x component for vector
	 * @param y the y component for vector
	 */
	public void setPosition(double x, double y) {
		position.set(x,y);
	}
	
	/**
	 * Sets the position by copying a vector's values.
	 *
	 * @param v the vector to copy from vector
	 */
	public void setPosition(VectorObject v) {
		position.set(v.getx(),v.gety());
	}
	
	/**
	 * Sets the velocity from its components.
	 *
	 * @param x the x component for vector
	 * @param y the y component for vector
	 */
	public void setVelocity(double x, double y) {
		velocity.set(x,y);
	}
	
	/**
	 * Sets the velocity by copying a vector's values.
	 *
	 * @param v the vector to copy
	 */
	public void setVelocity(VectorObject v) {
		velocity.set(v.getx(),v.gety());
	}
	
	/**
	 * Sets the acceleration from its components.
	 *
	 * @param x the x component for vector
	 * @param y the y component for vector
	 */
	public void setAcceleration(double x, double y) {
		acceleration.set(x,y);
	}
	
	/**
	 * Sets the acceleration by copying a vector's values.
	 *
	 * @param v the vector to copy
	 */
	public void setAcceleration(VectorObject v) {
		acceleration.set(v.getx(),v.gety());
	}
	
	/**
	 * Sets the radius.
	 *
	 * @param radius the radius in pixels
	 */
	public void setRadius(int radius) {
		this.radius = radius;
	}
	
	/**
	 * Sets the mass.
	 *
	 * @param mass the new mass
	 */
	public void setMass(double mass) {
		this.mass = mass;
	}
	
	/**
	 * Sets whether this particle is allowed to move.
	 *
	 * @param i true to let it move
	 */
	public void setUpdateable(boolean i) {
		this.updateable = i;
	}
	
	//GETTER METHODS
	/**
	 * Gets the position.
	 *
	 * @return the position vector
	 */
	public VectorObject getPosition() {
		return position;
	}
	
	/**
	 * Gets the velocity.
	 *
	 * @return the velocity vector
	 */
	public VectorObject getVelocity() {
		return velocity;
	}
	
	/**
	 * Gets the acceleration.
	 *
	 * @return the acceleration vector
	 */
	public VectorObject getAcceleration() {
		return acceleration;
	}
	
	/**
	 * Gets the radius.
	 *
	 * @return the radius in pixels
	 */
	public int getRadius() {
		return radius;
	}
	
	/**
	 * Gets the mass.
	 *
	 * @return the mass
	 */
	public double getMass() {
		return mass;
	}
	
	/**
	 * Checks whether this particle is allowed to move.
	 *
	 * @return true if it can move
	 */
	public boolean isUpdatable() {
		return updateable;
	}	
		
	/**
	 * Adds current position vector to the trail queue
	 */
	public void addToQueue() {
		trail.add(new VectorObject(position));
	}
	
	/**
	 * Returns the length of trail objects in queue
	 * @return int length of queue
	 */
	public int getQueueLength() {
		return trail.size();
	}
	
	/**
	 * Removes the oldest position object in the trail queue
	 */
	public void removeLast() {
		trail.remove();
	}
	
	/**
	 * Clears all position objects in trail queue
	 */
	public void clearTrails() {
		trail.clear();
	}
	/**
	 * Gets the trail queue
	 * @return queue
	 */
	public Queue<VectorObject> getQueue() {
		return trail;
	}
	
	/**
	 * Describes the particle. This format is what gets saved to the scenario file.
	 *
	 * @return position, velocity, mass and radius on separate lines
	 */
	@Override
	public String toString() {
		String output = "Position: " + position.toString();
		   output += "\nVelocity: " + velocity.toString();
		   output += "\nMass: " + mass;
		   output += "\nRadius: " + radius;
		
		return output;
	}
}
