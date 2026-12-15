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
package simulation.calculators;

import java.util.ArrayList;

import simulation.Particle;
import simulation.Toggler;
import simulation.VectorObject;
import simulation.Viewer;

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
	private final double dt;

	
	public CollisionCalculator(ArrayList<Particle> list, Toggler clock, Viewer viewer) {
		this.list = list;
		this.viewer = viewer;		
		this.dt = clock.getFPS() * .01;
	}
	
	public void update(boolean collide) {
		for(Particle p : list) {
			updateWallCollision(p);
		}
		
		if(collide == true) {	
			for(Particle p1 : list) {
				for(Particle p2 : list) {
					if(p1 != p2) {
						updateParticleCollision(p1, p2);
					}
				}
			}
		}
	}
		
	
	public void updateWallCollision(Particle p) {

		double Vx = p.getVelocity().getx();
		double Vy = p.getVelocity().gety();
		
		double Ax = p.getAcceleration().getx();
		double Ay = p.getAcceleration().gety();
		
		int height = viewer.getHeight();
		int width = viewer.getWidth();
		int radius = p.getRadius();
		
		if(p.isUpdatable() == true) {
			Vx = Vx + Ax * dt;
			Vy = Vy + Ay * dt;
		
		double Sx = p.getPosition().getx() + Vx * dt;
		double Sy = p.getPosition().gety() + Vy * dt;
			
		//RIGHT
			double right = width - radius;
			if(Sx >= right && Vx > 0) {
				double nextDistance = Sx - right;
			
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
			double down = height - radius;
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
			p.setVelocity(Vx, Vy);
		}
		
	}
		
	
	public void updateParticleCollision(Particle p1, Particle p2) {
		VectorObject p1predicted = VectorObject.add(p1.getPosition(), p1.getVelocity().scale(dt));
		VectorObject p2predicted = VectorObject.add(p2.getPosition(), p2.getVelocity().scale(dt));
		
		VectorObject p1current = p1.getPosition();
		VectorObject p2current = p2.getPosition();
		
		VectorObject predictedLength = VectorObject.add(p2predicted, p1predicted.scale(-1));
		VectorObject currentLength = VectorObject.add(p2current, p1current.scale(-1));
				
		//if they will phase into one another
		if(predictedLength.getMagnitude() < p1.getRadius() + p2.getRadius()) {
			
			VectorObject axis = VectorObject.add(p2current, p1current.scale(-1));
			axis = axis.getUnit();
			
			VectorObject v1i = p1.getVelocity().project(axis);
			VectorObject v2i = p2.getVelocity().project(axis);
			
			
				//if they will get closer to one another and they are about to phase into one another
			
			double m1 = p1.getMass();
			double m2 = p2.getMass();
			
			if(predictedLength.getMagnitude() < currentLength.getMagnitude()) {
					
				VectorObject v1f = v1i.scale((m1 - m2));
					v1f = VectorObject.add(v1f, v2i.scale(2 * m2));
					v1f = v1f.scale(1/(m1 + m2));
						
				VectorObject v2f = v2i.scale(m2 - m1);
					v2f = VectorObject.add(v2f, v1i.scale(2 * m1));
					v2f = v2f.scale(1/(m1 + m2));
						
					//i can set both in such a way because then when the loop gets to p2 it just isnt going to collide
				
				p1.setVelocity(v1f);
				p2.setVelocity(v2f);
			}
			
			//if they are already phasing currently
			if(currentLength.getMagnitude() < p1.getRadius() + p2.getRadius()) {
				double overlap = currentLength.getMagnitude() - p1.getRadius() - p2.getRadius();
				
				//p1 moves a lot if p2 has high mass
				VectorObject p1correctionVector = axis.scale(overlap * m2 / (m1 + m2));
				VectorObject p2correctionVector = axis.scale(overlap * m1 / (m1 + m2));
				
				
				VectorObject p1new = VectorObject.add(p1current, p1correctionVector);
				VectorObject p2new = VectorObject.add(p2current, p2correctionVector.scale(-1));
				
				p1.setPosition(p1new);
				p2.setPosition(p2new);
			}
		}
	}
}
