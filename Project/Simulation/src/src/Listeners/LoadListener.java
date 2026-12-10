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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

import src.Particle;
import src.VectorObject;
import src.Viewer;

/**
 * Purpose: The reponsibility of LoadListener is ...
 *
 * LoadListener is-a ...
 * LoadListener is ...
 */
public class LoadListener implements ActionListener
{
	
	ArrayList<Particle> list;
	File file;
	Viewer viewer;
	
	public LoadListener(ArrayList<Particle> list, Viewer viewer, File file) {
		this.list = list;
		this.file = file;
		this.viewer = viewer;
	}

	@Override
	public void actionPerformed(ActionEvent e)
	{
		list.clear();
		Scanner scnr = null;
		try {
			scnr = new Scanner(file);
			
			double Sx;
			double Sy;
			
			double Vx;
			double Vy;
			
			while(scnr.hasNext()) {
				scnr.next();
				scnr.next();
				scnr.next();
				
				Sx = scnr.nextDouble();
				Sy = scnr.nextDouble();
				
				scnr.next();
				Vx = scnr.nextDouble();
				Vy = scnr.nextDouble();
				
				VectorObject position = new VectorObject(Sx,Sy);
				VectorObject velocity = new VectorObject(Vx,Vy);
				
				Particle p = new Particle(viewer);
				p.setPosition(position);
				p.setVelocity(velocity);
				
				list.add(p);
			}
		}
		catch (Exception exception) {
			System.err.println("Error loading scenario");
		}
		finally {
			if(scnr != null) {
				scnr.close();
			}
		}
	}
	
	
}
