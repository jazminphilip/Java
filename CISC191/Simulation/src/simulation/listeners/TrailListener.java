package simulation.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

public class TrailListener implements ActionListener{
	private Toggler toggler = null;
	
	public TrailListener(Toggler toggler) {
		this.toggler = toggler;
	}
	
	public void actionPerformed(ActionEvent e)
	{
		toggler.toggleTrails();		
	}
}
