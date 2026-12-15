package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

import javax.swing.JButton;

import simulation.Particle;
import simulation.VectorObject;

/**
 * Purpose: The reponsibility of LoadButton is ...
 *
 * LoadButton is-a ...
 * LoadButton is ...
 */

public class LoadButton extends JButton
{
	private String buttonText = "Load";
	private ArrayList<Particle> list;
	
	public LoadButton(ArrayList<Particle> list) {
		super();
		this.setText(buttonText);
		this.addActionListener(new LoadListener());
		this.list = list;
	}
	
	private class LoadListener implements ActionListener
	{		
		
		File file = new File("src//simulation//scenarios", "scenario" + ".txt");
		private ArrayList<Particle> newList = null;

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
			}
			catch (Exception exception) {
				System.err.println("Error loading scenario");
			}
			
			finally {
				list.clear();
				list.addAll(newList); //changes the references
										//newList memory is reallocated automatically?
				if(scnr != null) {
					scnr.close();
				}
			}
		}
		
		
	}
}
