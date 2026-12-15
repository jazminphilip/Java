package simulation.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

/**
 * Purpose: The reponsibility of AcclerationListener is ...
 *
 * AcclerationListener is-a ...
 * AcclerationListener is ...
 */
public class AcclerationListener implements ActionListener
{		
		Toggler toggler = null;
		
		public AcclerationListener(Toggler toggler) {
			this.toggler = toggler;
		}
		@Override
		public void actionPerformed(ActionEvent e)
		{
			toggler.toggleAccelerations();		
		}
		
	}
