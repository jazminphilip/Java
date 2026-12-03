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
package src.Buttons;

import javax.swing.JButton;

import src.Listeners.PauseListener;

/**
 * Purpose: The reponsibility of PauseButton is ...
 *
 * PauseButton is-a ...
 * PauseButton is ...
 */
public class PauseButton extends JButton
{
	PauseListener p;
	public PauseButton() {
		super();
	}
	
	public PauseButton(String name, PauseListener p) {
		super(name);
		this.addActionListener(p);
		this.p = p;
	}
	
}
