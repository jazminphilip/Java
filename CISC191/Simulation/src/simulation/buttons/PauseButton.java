package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import simulation.Toggler;

/**
 * Purpose: The reponsibility of PauseButton is ...
 *
 * PauseButton is-a ...
 * PauseButton is ...
 */
public class PauseButton extends JButton
{
	Toggler toggler = null;
	PauseButton button = this;
	String buttonText = "Play";

	public PauseButton(Toggler toggler) {
		super();
		this.setText(buttonText);
		this.addActionListener(new PauseListener());
		this.toggler = toggler;
	}
	

	private class PauseListener implements ActionListener
	{
		
		@Override
		public void actionPerformed(ActionEvent e)
		{
			toggler.toggleTimer();
			
			buttonText = (buttonText.equals("Pause")) ? "Play" : "Pause";
			
			button.setText(buttonText);
			}
		}
		
	}
