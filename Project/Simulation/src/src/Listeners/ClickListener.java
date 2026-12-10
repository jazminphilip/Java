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
* Version: 2026-12-09
*/
package src.Listeners;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import src.Particle;
import src.Viewer;

/**
 * Purpose: The reponsibility of MouseListener is ...
 *
 * MouseListener is-a ...
 * MouseListener is ...
 */
public class ClickListener implements MouseListener
{
	private ArrayList<Particle> list;
	private Viewer viewer;
	
	public ClickListener(ArrayList<Particle> list, Viewer viewer) {
		this.list = list;
		this.viewer = viewer;
	}
	
	@Override
	public void mouseClicked(MouseEvent e)
	{
		System.out.println("click");
	}

	@Override
	public void mousePressed(MouseEvent e)
	{
		
	}

	@Override
	public void mouseReleased(MouseEvent e)
	{
		int x = e.getX();
		int y = e.getY();
		Particle p = new Particle(viewer);
		
		p.setPosition(x,y);
		list.add(p);
		
	}

	@Override
	public void mouseEntered(MouseEvent e)
	{
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e)
	{
		// TODO Auto-generated method stub
		
	}
	
}
