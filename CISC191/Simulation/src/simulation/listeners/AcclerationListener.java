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
* Version: 2026-12-14
*/
package simulation.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import simulation.Toggler;

/**
 * Purpose: The reponsibility of AcclerationListener is ...
 *
 * AcclerationListener is-a ...
 * AcclerationListener is ...
 */
public class AcclerationListener implements ActionListener
{		
		Toggler toggler = null;
		
		public AcclerationListener(Toggler toggler) {
			this.toggler = toggler;
		}
		@Override
		public void actionPerformed(ActionEvent e)
		{
			toggler.toggleAccelerations();		
		}
		
	}
