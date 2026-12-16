package simulation.buttons;

import java.util.ArrayList;

import simulation.Particle;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Removes all particles.
 *
 * IS-A: JButton
 * HAS-A: ArrayList of many Particles, ClearListener
 *
 * @author Philip Jazmin
 */
public class ClearButton extends Button
{
	
	private ArrayList<Particle> list = null;
	
	/**
	 * Creates the button.
	 *
	 * @param list the particles it works on
	 */
	public ClearButton(ArrayList<Particle> list) {
		super("Clear");
		this.list = list;
		this.addActionListener(new ClearListener());
	}
	
	@Override
	public void click()
	{
		list.clear();
		
	}	
	
	/**
	 * Handles clicks on the ClearButton.
	 *
	 * IS-A: ActionListener
	 * HAS-A: nothing of its own (uses the button's list)
	 */
	private class ClearListener implements ActionListener {
		
		/**
		 * Clears the particle list.
		 *
		 * @param e the button click event
		 */
		@Override
		public void actionPerformed(ActionEvent e) {
			click();			
		}	
	}


}
