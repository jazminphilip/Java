package simulation.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

/**
 * Purpose: The reponsibility of CollisionListener is ...
 *
 * CollisionListener is-a ...
 * CollisionListener is ...
 */
public class CollisionListener implements ActionListener
{
	
	Toggler toggler = null;
	
	public CollisionListener(Toggler toggler) {
		this.toggler = toggler;
	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		toggler.toggleCollisions();		
	}
	
}
