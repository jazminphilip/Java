package simulation;
import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;

/**
 * Draws the particles.
 *
 * IS-A: JPanel
 * HAS-A: ArrayList of many Particles
 *
 * @author Philip Jazmin
 */
public class Panel extends JPanel //paintComponent was used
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
		for(int i = 0; i < list.size(); i++) {
			Particle particle = list.get(i);
			VectorObject position = particle.getPosition();
			g.drawOval((int) position.getx(), (int) position.gety(), 2 * particle.getRadius(), 2 * particle.getRadius());
				//type cast to int to fit arguments
				//multiply by two because its the semi major and semi minor axis of an oval no radii
		}		
	}
}
