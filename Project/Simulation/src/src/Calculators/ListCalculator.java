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
* Version: 2026-12-05
*/
package src.Calculators;

import java.util.ArrayList;

import src.Model;
import src.Particle;
import src.Viewer;

/**
 * Purpose: The reponsibility of ListCalculator is ...
 *
 * ListCalculator is-a ...
 * ListCalculator is ...
 */
public class ListCalculator
{
	private final ArrayList<Particle> list;
	
	public void addParticle(Particle particle) {
		list.add(particle);
	}
	
	public ListCalculator(ArrayList<Particle> list) {
		this.list = list;
	}
	
	public void center(Model model, Viewer viewer, int x, int y, int mass) {
			Particle test = new Particle(viewer);
			test.setPosition(x, y);
			//test.setUpdateable(false);
			test.setMass(mass);
			addParticle(test);
			}
	}
