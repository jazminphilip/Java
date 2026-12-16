package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

/**
 * Plays and pauses the simulation.
 *
 * IS-A: JButton
 * HAS-A: Toggler, PauseListener
 *
 * @author Philip Jazmin
 */
public class PauseButton extends Button
{
	private Toggler toggler = null;
	private PauseButton button = this;

	/**
	 * Creates the button, labeled Play.
	 *
	 * @param toggler the clock to pause and resume
	 */
	public PauseButton(Toggler toggler) {
		super("Play");
		this.addActionListener(new PauseListener());
		this.toggler = toggler;
	}
	

	@Override
	/**
	 * Changes the state of the simulation and also flips the text of button
	 */
	public void click()
	{
		toggler.toggleTimer();
		
		String nextName = (this.getText().equals("Pause")) ? "Play" : "Pause";
		
		button.setText(nextName);	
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
			click();
			}
		}
}
