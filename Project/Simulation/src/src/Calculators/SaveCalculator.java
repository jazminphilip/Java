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

import java.io.*;
import java.util.ArrayList;

import src.Clock;
import src.Particle;

/**
 * Purpose: The reponsibility of SaveCalculator is ...
 *
 * SaveCalculator is-a ...
 * SaveCalculator is ...
 */
public class SaveCalculator
{
	private final ArrayList<Particle> list;
	private final Clock clock;
	
	public SaveCalculator(ArrayList<Particle> list, Clock clock) {
		this.list = list;
		this.clock = clock;
	}
	
	public void save() {
		clock.pause();
		
		File file = new File("src/Scenarios/scenario1.txt");
		
		try {
			file.createNewFile();
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println("Cannot save");
		}
	}
}
