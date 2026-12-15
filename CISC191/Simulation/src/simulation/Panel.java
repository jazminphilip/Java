package simulation;
import java.awt.*;
import java.util.ArrayList;

import javax.swing.*;

/**
 * Purpose: The reponsibility of Panel is ...
 *
 * Panel is-a ...
 * Panel is ...
 */
public class Panel extends JPanel //paintComponent was used
{
	ArrayList<Particle> list;
	
	public Panel(ArrayList<Particle> list) {
		this.list = list;
	}
	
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
