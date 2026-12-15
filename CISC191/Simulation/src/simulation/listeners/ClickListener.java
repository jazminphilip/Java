package simulation.listeners;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JTextField;

import simulation.Particle;
import simulation.VectorObject;

public class ClickListener implements MouseListener
{
	private ArrayList<Particle> list;
	
	private Double radius = 10.0;
	private Double mass = 10.0;
	private Double velocity = 50.0;
	
	private JTextField massBox = null;
	private JTextField radiusBox = null;
	private JTextField velocityBox = null;
	
	public ClickListener(ArrayList<Particle> list) {
		this.list = list;
	}
	
	public void addBoxes(JTextField massBox, JTextField radiusBox, JTextField velocityBox) {
		this.massBox = massBox;
		new TextPrompt("Mass", massBox);
		
		this.radiusBox = radiusBox;
		new TextPrompt("Radius", radiusBox);

		this.velocityBox = velocityBox;		
		new TextPrompt("Velocity", velocityBox);
	}

	int xInitial;
	int yInitial;
	
	int xTarget;
	int yTarget;
	
	@Override
	public void mouseClicked(MouseEvent click)
	{		
		
		//THIS IS FOR PARTICLE CHANGES
		try {
			mass = Double.parseDouble(massBox.getText());
		}
		catch(Exception e) {
			massBox.setText(mass.toString());
		}
		
		try {
			radius = Double.parseDouble(radiusBox.getText());
		}
		catch(Exception e) {
			radiusBox.setText(radius.toString());
		}
		
		try {
			velocity = Double.parseDouble(velocityBox.getText());
		}
		catch(Exception e) {
			velocityBox.setText(velocity.toString());
		}
		
	}

	@Override
	public void mousePressed(MouseEvent press)
	{
		xInitial = press.getX();
		yInitial = press.getY();
	}

	@Override
	public void mouseReleased(MouseEvent release)
	{
		Particle p = new Particle();
		p.setPosition(xInitial,yInitial);
		
		xTarget = release.getX();
		yTarget = release.getY();
		
		int x = xTarget - xInitial;
		int y = yTarget - yInitial;
		
		
		VectorObject velocityVector = (x == 0 || y == 0) ? new VectorObject(0, 0) : (new VectorObject(x, y)).getUnit();
		
		velocityVector = velocityVector.scale(velocity);
		
		p.setVelocity(velocityVector);
		
		
		p.setRadius(radius.intValue());
		p.setMass(mass);
		
		list.add(p);
		
	}

	@Override
	public void mouseEntered(MouseEvent e)
	{
		
	}

	@Override
	public void mouseExited(MouseEvent e)
	{
		// TODO Auto-generated method stub
		
	}
	
}
