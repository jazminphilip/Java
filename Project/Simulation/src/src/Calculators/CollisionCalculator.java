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
* Version: 2026-12-04
*/
package src.Calculators;

import java.util.ArrayList;

import javax.swing.Timer;

import src.Clock;
import src.Particle;
import src.Viewer;

/**
 * Purpose: The reponsibility of CollisionCalculator is ...
 *
 * CollisionCalculator is-a ...
 * CollisionCalculator is ...
 */
public class CollisionCalculator
{
	private final ArrayList<Particle> list;
	private final Viewer viewer;
	private final Clock clock;
	
	public CollisionCalculator(ArrayList<Particle> list, Clock clock, Viewer viewer) {
		this.list = list;
		this.viewer = viewer;		
		this.clock = clock;
	}
	
	public void update() {
		for(Particle p : list) {
			p.updateNew();
		}
	}	
	
	public void updateNew(Particle p) {

		double Vx = p.getVelocity().getx();
		double Vy = p.getVelocity().gety();
		
		double Ax = p.getAcceleration().getx();
		double Ay = p.getAcceleration().gety();
		
		int height = viewer.getHeight();
		int width = viewer.getWidth();
		int radius = p.getRadius();
		
		if(p.isUpdatable() == true) {
			int dt = clock.getFPS();
			
			Vx = Vx + Ax * dt;
			Vy = Vy + Ay * dt;
		
		double Sx = p.getPosition().getx() + Vx * dt;
		double Sy = p.getPosition().gety() + Vy * dt;
			
		//RIGHT
			double right = width - 4 * radius - 1000;
			if(Sx >= right && Vx > 0) {
				double nextDistance = Sx - width + 4 * radius;
			
				Vx = Vx * -1;
				Sx = right - nextDistance;
			}
		
		//LEFT
			double left = 0;
			if(Sx <= left && Vx < 0) {
				double nextDistance = Sx * -1; //strictly to left (is negative)
				Vx = Vx * -1;
				Sx = left + nextDistance;
			}

		
		//DOWN
			double down = height - 6 * radius;
			if(Sy >= down && Vy > 0) {
				double nextDistance = Sy - down;
				Vy = Vy * -1;
				Sy = down - nextDistance;
			}
		
		
		//UP
			double up = 0;
			if(Sy <= up && Vy < 0) {
				double nextDistance = up - Sy;
				Vy = Vy * -1;
				Sy = up + nextDistance;
			}
		
			p.setPosition(Sx, Sy);
			p.setVelocity(Vx,Vy);
		}
		
	}
}
