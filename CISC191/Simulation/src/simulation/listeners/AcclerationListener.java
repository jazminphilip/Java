package simulation.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

/**
 * Responds to the acceleration checkbox.
 *
 * IS-A: ActionListener
 * HAS-A: Toggler
 *
 * @author Philip Jazmin
 */
public class AcclerationListener implements ActionListener
{		
	private Toggler toggler = null;
		
		/**
		 * Creates the listener.
		 *
		 * @param toggler the settings to change
		 */
		public AcclerationListener(Toggler toggler) {
			this.toggler = toggler;
		}
		/**
		 * Turns acceleration on or off.
		 *
		 * @param e the checkbox event
		 */
		@Override
		public void actionPerformed(ActionEvent e)
		{
			toggler.toggleAccelerations();		
		}
		
	}
