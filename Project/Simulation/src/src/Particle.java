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
	private Viewer viewer;
	private double dt = .15;
	
	public Particle(Viewer viewer) {
		this.viewer = viewer;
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
	
	public void updateNew() {

		double Vx = this.getVelocity().getx();
		double Vy = this.getVelocity().gety();
		
		double Ax = this.getAcceleration().getx();
		double Ay = this.getAcceleration().gety();
		
		int height = viewer.getHeight();
		int width = viewer.getWidth();
		int radius = this.getRadius();
		
		if(this.updateable == true) {
			Vx = Vx + Ax * dt;
			Vy = Vy + Ay * dt;
		
		double Sx = this.getPosition().getx() + Vx * dt;
		double Sy = this.getPosition().gety() + Vy * dt;
			
		//RIGHT
			double right = width - 4 * radius;
			if(Sx >= right && Vx > 0) {
				double nextDistance = Sx - width + 4 * radius;
			
				Vx = Vx * -1;
				Sx = right - nextDistance;
			}
		
		//LEFT
			double left = 0;
			if(Sx <= left && Vx < 0) {
				double nextDistance = Sx * -1; //strictly to left (is negative)
				Vx = Vx * -1;
				Sx = left + nextDistance;
			}

		
		//DOWN
			double down = height - 6 * radius;
			if(Sy >= down && Vy > 0) {
				double nextDistance = Sy - down;
				Vy = Vy * -1;
				Sy = down - nextDistance;
			}
		
		
		//UP
			double up = 0;
			if(Sy <= up && Vy < 0) {
				double nextDistance = up - Sy;
				Vy = Vy * -1;
				Sy = up + nextDistance;
			}
		
			this.setPosition(Sx, Sy);
			this.setVelocity(Vx,Vy);
		}
		
	}
	@Override
	public String toString() {
		String output = "Position : " + position.toString();
		   output += "\nVelocity: " + velocity.toString();
		
		return output;
	}
}
