package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import simulation.Toggler;

/**
 * Plays and pauses the simulation.
 *
 * IS-A: JButton
 * HAS-A: Toggler, PauseListener
 *
 * @author Philip Jazmin
 */
public class PauseButton extends JButton
{
	private Toggler toggler = null;
	private PauseButton button = this;
	private String buttonText = "Play";

	/**
	 * Creates the button, labeled Play.
	 *
	 * @param toggler the clock to pause and resume
	 */
	public PauseButton(Toggler toggler) {
		super();
		this.setText(buttonText);
		this.addActionListener(new PauseListener());
		this.toggler = toggler;
	}
	

	/**
	 * Handles clicks on the PauseButton.
	 *
	 * IS-A: ActionListener
	 * HAS-A: nothing of its own (uses the button's Toggler)
	 */
	private class PauseListener implements ActionListener
	{
		
		/**
		 * Toggles the simulation and switches the label between Play and Pause.
		 *
		 * @param e the button click event
		 */
		@Override
		public void actionPerformed(ActionEvent e)
		{
			toggler.toggleTimer();
			
			buttonText = (buttonText.equals("Pause")) ? "Play" : "Pause";
			
			button.setText(buttonText);
			}
		}
		
	}
