/**
* Lead Author(s):
* @author jazmi; student ID
* @author Full name; student ID
* <<Add additional lead authors here>>
*
* Other Contributors:
* Full name; student ID or contact information if not in class
* <<Add additional contributors (mentors, tutors, friends) here, with contact information>>
*
* References:
* Morelli, R., & Walde, R. (2016).
* Java, Java, Java: Object-Oriented Problem Solving
* https://open.umn.edu/opentextbooks/textbooks/java-java-java-object-oriented-problem-solving
*
* <<Add more references here>>
*
* Version: 2026-12-02
*/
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
	Toggler clock = null;
	PauseButton button = this;
	String buttonText = "Play";

	public PauseButton(Toggler clock) {
		super();
		this.setText(buttonText);
		this.addActionListener(new PauseListener());
		this.clock = clock;
	}
	

	private class PauseListener implements ActionListener
	{
		
		@Override
		public void actionPerformed(ActionEvent e)
		{
			clock.toggleTimer();
			
			buttonText = (buttonText.equals("Pause")) ? "Play" : "Pause";
			
			button.setText(buttonText);
			}
		}
		
	}
