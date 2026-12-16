package simulation.buttons;

import javax.swing.JButton;

/**
 * Abstract class for all buttons to inherit from
 *
 * IS-A: JButton
 *
 * @author Philip Jazmin
 */
public abstract class Button extends JButton
{
	
	/**
	 * 
	 * Forces all child classes to have a click functionality
	 */
	public abstract void click();
	
	/**
	 * 
	 * Constructor that sets name to each button
	 * @param name
	 */
	public Button(String name) {
		this.setText(name);
	}
}
