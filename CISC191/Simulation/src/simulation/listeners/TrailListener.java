package simulation.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

public class TrailListener implements ActionListener{
	
	private Toggler toggler = null;
	
	/**
	 * Creates the listener.
	 *
	 * @param toggler the settings to change
	 */
	public TrailListener(Toggler toggler) {
		this.toggler = toggler;
	}
	
	/**
	 * Turns trails on or off.
	 *
	 * @param e the checkbox event
	 */
	public void actionPerformed(ActionEvent e)
	{
		toggler.toggleTrails();		
	}
}
