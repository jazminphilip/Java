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
import java.util.ArrayList;

import src.Particle;

/**
 * Purpose: The reponsibility of LoadListener is ...
 *
 * LoadListener is-a ...
 * LoadListener is ...
 */
public class LoadListener implements ActionListener
{
	
	ArrayList<Particle> list;
	
	public LoadListener(ArrayList<Particle> list) {
		this.list = list;
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		list.clear();
		System.out.println("Load");
	}
	
	
}
