package simulation.listeners;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JTextField;

import simulation.Particle;
import simulation.VectorObject;

/**
 * Creates particles from mouse input, using the values in the text boxes.
 *
 * <p><b>IS-A:</b> MouseListener
 * <p><b>HAS-A:</b> ArrayList of many Particles, three JTextFields (mass, radius, velocity)
 *
 * @author Philip Jazmin
 */
public class ClickListener implements MouseListener
{
	private ArrayList<Particle> list;
	
	private Double radius = 5.0;
	private Double mass = 10.0;
	private Double velocity = 50.0;
	
	private JTextField massBox = null;
	private JTextField radiusBox = null;
	private JTextField velocityBox = null;
	
	/**
	 * Creates the listener.
	 *
	 * @param list the list new particles are added to
	 */
	public ClickListener(ArrayList<Particle> list) {
		this.list = list;
	}
	
	/**
	 * Connects the input boxes and gives each a placeholder label.
	 *
	 * @param massBox box for mass
	 * @param radiusBox box for radius
	 * @param velocityBox box for speed
	 */
	public void addBoxes(JTextField massBox, JTextField radiusBox, JTextField velocityBox) {
		this.massBox = massBox;
		new TextPrompt("Mass", massBox);
		
		this.radiusBox = radiusBox;
		new TextPrompt("Radius", radiusBox);

		this.velocityBox = velocityBox;		
		new TextPrompt("Velocity", velocityBox);
	}

	int xInitial;
	int yInitial;
	
	int xTarget;
	int yTarget;
	
	/**
	 * User defined Exception for invalid inputs into the text boxes
	 */
	private class InvalidInput extends Exception {
		/**
		 * 
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * Creates the Exception
		 *
		 * @param input from textbox
		 */
		private InvalidInput(String input) {
			super("Invalid Input: " + input);
		}
		
	}
	/**
	 * Reads the text boxes. An invalid entry is reset to the last valid value.
	 *
	 * @param click the mouse event
	 */
	@Override
	public void mouseClicked(MouseEvent click)
	{		
		
		//THIS IS FOR PARTICLE CHANGES
		//Exceptions in case that the input is actually a string instead
		
		try {
			if(Double.parseDouble(massBox.getText()) <= 0){
				throw new InvalidInput(massBox.getText());
			}
			
			else {
				mass = Double.parseDouble(massBox.getText());
			}
			
		}
		
		catch(Exception e) {			
			massBox.setText(mass.toString());
		}
		
		try {
			if(Double.parseDouble(radiusBox.getText()) <= 0){
				throw new InvalidInput(radiusBox.getText());
			}
			radius = Double.parseDouble(radiusBox.getText());
		}
		catch(Exception e) {
			radiusBox.setText(radius.toString());
		}
		
		try {
			velocity = Double.parseDouble(velocityBox.getText());
		}
		catch(Exception e) {
			velocityBox.setText(velocity.toString());
		}
		
	}

	/**
	 * Records where the drag started.
	 *
	 * @param press the mouse event
	 */
	@Override
	public void mousePressed(MouseEvent press)
	{
		xInitial = press.getX();
		yInitial = press.getY();
	}

	/**
	 * Adds a particle at the start point, moving in the drag direction.
	 *
	 * @param release the mouse event
	 */
	@Override
	public void mouseReleased(MouseEvent release)
	{
		Particle p = new Particle();
		p.setPosition(xInitial,yInitial);
		
		xTarget = release.getX();
		yTarget = release.getY();
		
		int x = xTarget - xInitial;
		int y = yTarget - yInitial;
		
		
		VectorObject velocityVector = (x == 0 || y == 0) ? new VectorObject(0, 0) : (new VectorObject(x, y)).getUnit();
		
		velocityVector = velocityVector.scale(velocity);
		
		p.setVelocity(velocityVector);
		
		
		p.setRadius(radius.intValue());
		
		p.setMass(mass);
		
		list.add(p);
		
	}

	/**
	 * Not used.
	 *
	 * @param e the mouse event
	 */
	@Override
	public void mouseEntered(MouseEvent e)
	{
		
	}

	/**
	 * Not used.
	 *
	 * @param e the mouse event
	 */
	@Override
	public void mouseExited(MouseEvent e)
	{
		// TODO Auto-generated method stub
		
	}
	
}
