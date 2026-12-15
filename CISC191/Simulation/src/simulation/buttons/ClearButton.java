package simulation.buttons;

import java.util.ArrayList;

import javax.swing.JButton;

import simulation.Particle;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/**
 * Purpose: The reponsibility of ClearButton is ...
 *
 * ClearButton is-a ...
 * ClearButton is ...
 */
public class ClearButton extends JButton
{
	
	ArrayList<Particle> list = null;
	private final String buttonText = "Clear";
	
	public ClearButton(ArrayList<Particle> list) {
		this.list = list;
		this.setText(buttonText);
		this.addActionListener(new ClearListener());
	}
	
	private class ClearListener implements ActionListener {
		
		@Override
		public void actionPerformed(ActionEvent e) {
			list.clear();			
		}	
	}	
}
