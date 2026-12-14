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
* Version: 2026-11-11
*/
package src;
/**
 * Purpose: The reponsibility of Particle is ...
 *
 * Particle is-a ...
 * Particle is ...
 */
public class Particle 
{
	private VectorObject position;
	private VectorObject velocity;
	private VectorObject acceleration;
	private boolean updateable = true;
	
	private double mass = 10;
	private int radius = 10;
	
	public Particle() {
		this.position = new VectorObject();
		this.velocity = new VectorObject();
		this.acceleration = new VectorObject();
	}
	
	//SET METHODS
	public void setPosition(double x, double y) {
		position.set(x,y);
	}
	
	public void setPosition(VectorObject v) {
		position.set(v.getx(),v.gety());
	}
	
	public void setVelocity(double x, double y) {
		velocity.set(x,y);
	}
	
	public void setVelocity(VectorObject v) {
		velocity.set(v.getx(),v.gety());
	}
	
	public void setAcceleration(double x, double y) {
		acceleration.set(x,y);
	}
	
	public void setAcceleration(VectorObject v) {
		acceleration.set(v.getx(),v.gety());
	}
	
	public void setRadius(int radius) {
		this.radius = radius;
	}
	
	public void setMass(double mass) {
		this.mass = mass;
	}
	
	public void setUpdateable(boolean i) {
		this.updateable = i;
	}
	
	//GETTER METHODS
	public VectorObject getPosition() {
		return position;
	}
	
	public VectorObject getVelocity() {
		return velocity;
	}
	
	public VectorObject getAcceleration() {
		return acceleration;
	}
	
	public int getRadius() {
		return radius;
	}
	
	public double getMass() {
		return mass;
	}
	
	public boolean isUpdatable() {
		return updateable;
	}
	
	
		
	@Override
	public String toString() {
		String output = "Position: " + position.toString();
		   output += "\nVelocity: " + velocity.toString();
		   output += "\nMass: " + mass;
		   output += "\nRadius: " + radius;
		
		return output;
	}
}
