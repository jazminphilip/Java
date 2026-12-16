package simulation;
import java.lang.Math;

/**
 * A 2D vector used for the physics math.
 *
 * IS-A: Object
 * HAS-A: no object fields, only x and y values
 *
 * @author Philip Jazmin
 */
public class VectorObject
{
	private double x = 0;
	private double y = 0;
	
	/**
	 * Creates a vector from components.
	 *
	 * @param x the x component for vector
	 * @param y the y component for vector
	 */
	public VectorObject(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	/**
	 * Creates a zero vector.
	 */
	public VectorObject() {
		
	}
	
	/**
	 * Creates a copy of another vector.
	 *
	 * @param target the vector to copy
	 */
	public VectorObject(VectorObject target) {
		this.x = target.x;
		this.y = target.y;
	}
	
	//static methods are so great thank you so much
	/**
	 * Adds two vectors.
	 *
	 * @param vector1 the first vector
	 * @param vector2 the second vector
	 * @return a new vector holding the sum
	 */
	public static VectorObject add(VectorObject vector1, VectorObject vector2) {
		VectorObject output = new VectorObject();
		output.setx(vector1.getx() + vector2.getx());
		output.sety(vector1.gety() + vector2.gety());
		return output;
	}
	
	/**
	 * Calculates the dot product.
	 *
	 * @param v1 the first vector 
	 * @param v2 the second vector
	 * @return the dot product
	 */
	public static double dot(VectorObject v1, VectorObject v2) {
		double output = 0;
		output += v1.getx() * v2.getx();
		output += v1.gety() * v2.gety();
		return output;
	}
	
	//GETTERS
	/**
	 * Gets the x component.
	 *
	 * @return x
	 */
	public double getx() {
		return x;
	}
	
	/**
	 * Gets the y component.
	 *
	 * @return y
	 */
	public double gety() {
		return y;
	}
	
	/**
	 * Gets the length of the vector.
	 *
	 * @return the magnitude
	 */
	public double getMagnitude() {
		return Math.sqrt((x * x + y * y));
	}
	
	/**
	 * Gets a vector of length 1 in the same direction. A zero vector gives NaN values.
	 *
	 * @return a new unit vector
	 */
	public VectorObject getUnit() {
		VectorObject output = new VectorObject(this); //make sure its a copy
		double x = output.getx() / output.getMagnitude();
		double y = output.gety() / output.getMagnitude();
		output.set(x,y);
		return output;
	}
	
	//SETTERS
	/**
	 * Sets the x component.
	 *
	 * @param x the new x
	 */
	public void setx(double x) {
		this.x = x;
	}
	
	/**
	 * Sets the y component.
	 *
	 * @param y the new y
	 */
	public void sety(double y) {
		this.y = y;
	}
	
	/**
	 * Sets both components.
	 *
	 * @param x the new x
	 * @param y the new y
	 */
	public void set(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	/**
	 * Multiplies the vector by a number without changing this one.
	 *
	 * @param constant the scale factor
	 * @return a new scaled vector
	 */
	public VectorObject scale(double constant) {
		VectorObject output = new VectorObject();
		output.setx(this.getx() * constant);
		output.sety(this.gety() * constant);
		
		return output;
	}
	
	/**
	 * Adds another vector to this one, changing this one.
	 *
	 * @param p the vector to add
	 */
	public void add(VectorObject p) {
		this.x += p.getx();
		this.y += p.gety();
	}
	
	/**
	 * Projects this vector onto a direction.
	 *
	 * @param direction the vector to project onto
	 * @return a new vector along the direction
	 */
	public VectorObject project(VectorObject direction) {
		double comp = dot(this, direction);
		comp /= Math.pow(direction.getMagnitude() , 2);
		
		VectorObject output = direction.scale(comp);
		
		return output;
	}
	
	/**
	 * Writes the components separated by a space.
	 *
	 * @return the text "x y"
	 */
	@Override
	public String toString() {
		return this.x + " " + this.y;
	}
		
}
