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
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import src.Clock;
import src.Particle;

/**
 * Purpose: The reponsibility of SaveListener is ...
 *
 * SaveListener is-a ...
 * SaveListener is ...
 */
public class SaveListener implements ActionListener
{
	
	private final ArrayList<Particle> list;
	private final Clock clock;
	
	
	public SaveListener(ArrayList<Particle> list, Clock clock) {
		this.list = list;
		this.clock = clock;
	}
	
	public void save() {
		
		File file = new File("src//src//Scenarios", "3-body.txt"); //relative directory
		PrintWriter writer = null;
		
		try {
			writer = new PrintWriter(new FileWriter(file, false));
			
			file.createNewFile();
			
			String input = "";
			
			for(int i = 0; i < list.size(); i++) {
				input += "Particle " + (i + 1) + "\n";
				input += list.get(i) + "\n\n";			
			}
			
			writer.println(input);
			
			System.out.println("saved");
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println("Cannot save");
			
		}
		
		finally {
			if(writer != null) {
				writer.close();
			}
		}
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		save();
		System.out.println("yose");
		
	}
	
}
