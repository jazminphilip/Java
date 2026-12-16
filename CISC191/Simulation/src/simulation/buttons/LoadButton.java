package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import javax.swing.JButton;

import simulation.Particle;
import simulation.VectorObject;

/**
 * Loads particles from scenario.txt.
 *
 * IS-A: JButton
 * HAS-A: ArrayList of many Particles, LoadListener
 *
 * @author Philip Jazmin
 */
public class LoadButton extends JButton
{
	private String buttonText = "Load";
	private ArrayList<Particle> list;
	
	/**
	 * Creates the button.
	 *
	 * @param list the particles it works on
	 */
	public LoadButton(ArrayList<Particle> list) {
		super();
		this.setText(buttonText);
		this.addActionListener(new LoadListener());
		this.list = list;
	}
	
	/**
	 * Handles clicks on the LoadButton.
	 *
	 * IS-A: ActionListener
	 * HAS-A: File, ArrayList of newly loaded Particles
	 */
	private class LoadListener implements ActionListener
	{		
		
		File file = new File("src//simulation//scenarios", "scenario" + ".txt");
		private ArrayList<Particle> newList = null;

		/**
		 * Replaces the current particles with those in the file. If reading fails,
		 * the list is unchanged.
		 *
		 * @param e the button click event
		 */
		@Override
		public void actionPerformed(ActionEvent e)
		{
			Scanner scnr = null;
			newList = new ArrayList<Particle>();
			
			try {
				scnr = new Scanner(file);
				
				double Sx;
				double Sy;
				
				double Vx;
				double Vy;
				double mass;
				int radius;
				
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
					
					scnr.next();
					mass = scnr.nextDouble();
					
					scnr.next();
					radius = scnr.nextInt();
					
					Particle p = new Particle();
					p.setPosition(position);
					p.setVelocity(velocity);
					p.setMass(mass);
					p.setRadius(radius);
					
					newList.add(p);
				}
				//particles are kept in if load fails earlier
				list.clear();
				list.addAll(newList);
			}
			catch(FileNotFoundException e1) {
				System.err.println("File Not Found");
			}
			catch(InputMismatchException e2) {
				System.err.println("Error Fetching Particle Data");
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
}
