package simulation;
import java.awt.*;

import java.util.Queue;

import java.util.ArrayList;
import java.util.LinkedList;

import javax.swing.*;

/**
 * Draws the particles and the trails.
 *
 * IS-A: JPanel
 * HAS-A: ArrayList of many Particles
 *
 * @author Philip Jazmin
 */
public class Panel extends JPanel//paintComponent was used
{
	private ArrayList<Particle> list;
	
	/**
	 * Creates a panel that draws the given particles.
	 *
	 * @param list the particles to draw
	 */
	public Panel(ArrayList<Particle> list) {
		this.list = list;
	}
	
	/**
	 * Draws each particle as a black circle.
	 *
	 * @param g the graphics context to draw with
	 */
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(Color.BLACK);
		
		//this draws the particles
		for(int i = 0; i < list.size(); i++) {
			Particle particle = list.get(i);
			int radius = particle.getRadius();
			VectorObject position = particle.getPosition();
			
			g.drawOval((int) position.getx() - radius, (int) position.gety() - radius, 2 * particle.getRadius(), 2 * particle.getRadius());
				
			//this draws the trails
			for(VectorObject trailElement : particle.getQueue()) {
				g.drawOval((int) trailElement.getx() - radius, (int) trailElement.gety() - radius, 2 * particle.getRadius(), 2 * particle.getRadius());
				}
				//type cast to int to fit arguments
				//multiply by two because its the semi major and semi minor axis of an oval no radii
		}		
	}
}
