package simulation.buttons;

import java.util.ArrayList;

import javax.swing.JButton;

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
public class ClearButton extends JButton
{
	
	private ArrayList<Particle> list = null;
	private String buttonText = "Clear";
	
	/**
	 * Creates the button.
	 *
	 * @param list the particles it works on
	 */
	public ClearButton(ArrayList<Particle> list) {
		this.list = list;
		this.setText(buttonText);
		this.addActionListener(new ClearListener());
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
			list.clear();			
		}	
	}	
}
