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
package src.Listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;

import src.Clock;

/**
 * Purpose: The reponsibility of PauseButton is ...
 *
 * PauseButton is-a ...
 * PauseButton is ...
 */
public class PauseListener implements ActionListener
{
	private JButton button;
	private final Clock clock;
	
	public PauseListener(Clock clock) {
		this.clock = clock;
	}
	
	@Override
	public void actionPerformed(ActionEvent e)
	{
		clock.toggleState();
	}
	
}
