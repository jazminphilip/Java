
package simulation.calculators;


import java.util.ArrayList;

import simulation.Particle;
import simulation.VectorObject;

/**
 * Moves particles and handles bouncing off walls and each other.
 *
 * IS-A: Object
 * HAS-A: no fields
 *
 * @author Philip Jazmin
 */
public class CollisionCalculator
{
	/**
	 * Creates the calculator.
	 */
	public CollisionCalculator() {
	
	}
	
	/**
	 * Moves all particles one time step and resolves collisions.
	 *
	 * @param list the particles to update
	 * @param b true to collide particles with each other
	 * @param h the window height
	 * @param w the window width
	 * @param FPS frames per second, used to find the time step
	 */
	public void update(ArrayList<Particle> list, boolean collidable, boolean trailable, int h, int w, double FPS) {
		
		
		double dt = 1000/FPS * .001; //THIS NEEDS TO BE PRETTY SMALL TO MAKE IT GOOD
		for(Particle p : list) {
			updateWallCollision(p, trailable, h, w, dt);
		}
		
		if(collidable == true) {	
			for(Particle p1 : list) {
				for(Particle p2 : list) {
					if(p1 != p2) {
						updateParticleCollision(p1, p2, dt);
					}
				}
			}
		}
	}
		
	
	/**
	 * Applies acceleration and velocity to a particle and bounces it off the walls.
	 *	Wall collisions will always happen regardless of if the button is toggled or not
	 * @param p the particle to move
	 * @param h the window height
	 * @param w the window width
	 * @param dt the time step in seconds
	 */
	public void updateWallCollision(Particle p, boolean trailable, int h, int w, double dt) {

		double Vx = p.getVelocity().getx();
		double Vy = p.getVelocity().gety();
		
		double Ax = p.getAcceleration().getx();
		double Ay = p.getAcceleration().gety();
		
		int height = h;
		int width = w;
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
			double left = radius;
			if(Sx <= left && Vx < 0) {
				double nextDistance = left - Sx; //strictly to left (is negative)
				Vx = Vx * -1;
				Sx = left + nextDistance;
			}

		
		//DOWN
			double down = height - 2 * radius;
			if(Sy >= down && Vy > 0) {
				double nextDistance = Sy - down;
				Vy = Vy * -1;
				Sy = down - nextDistance;
			}
		
		
		//UP
			double up = radius;
			if(Sy <= up && Vy < 0) {
				double nextDistance = up - Sy;
				Vy = Vy * -1;
				Sy = up + nextDistance;
			}
		
			
			//handles trails which are not collideable
			if(trailable == true) {
				p.addToQueue();
				if(p.getQueueLength() > 10) {
					p.removeLast();
				}
			}
		
			
			if(trailable == false) {
				p.clearTrails();
			}
			
			System.out.println(p.getQueue());
			
			
			p.setPosition(Sx, Sy);
			p.setVelocity(Vx, Vy);
		}
		
	}
		
	
	/**
	 * Performs an elastic collision if two particles are about to overlap, and
	 * pushes apart particles that already overlap.
	 *
	 * @param p1 the first particle
	 * @param p2 the second particle
	 * @param dt the time step in seconds
	 */
	public void updateParticleCollision(Particle p1, Particle p2, double dt) {
		VectorObject p1predicted = VectorObject.add(p1.getPosition(), p1.getVelocity().scale(dt));
		VectorObject p2predicted = VectorObject.add(p2.getPosition(), p2.getVelocity().scale(dt));
		
		VectorObject p1current = p1.getPosition();
		VectorObject p2current = p2.getPosition();
		
		VectorObject predictedLength = VectorObject.add(p2predicted, p1predicted.scale(-1));
		VectorObject currentLength = VectorObject.add(p2current, p1current.scale(-1));
				
		//if they will phase into one another
		if(predictedLength.getMagnitude() < p1.getRadius() + p2.getRadius()) {
			
			VectorObject axis = VectorObject.add(p2current, p1current.scale(-1));
			
			if(axis.getMagnitude() == 0) {
				
				axis = new VectorObject(1, 0);
			}
			else {
				axis = axis.getUnit();
			}
			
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
