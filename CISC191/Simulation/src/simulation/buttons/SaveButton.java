package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import simulation.Particle;

/**
 * Saves the particles to scenario.txt.
 *
 * IS-A: JButton
 * HAS-A: ArrayList of many Particles, SaveListener
 *
 * @author Philip Jazmin
 */
public class SaveButton extends Button
{
	private ArrayList<Particle> list;

	
	/**
	 * Creates the button.
	 *
	 * @param list the particles it works on
	 */
	public SaveButton(ArrayList<Particle> list) {
		super("Save");
		this.list = list;
		this.addActionListener(new SaveListener());
		

	}
	
	/**
	 * Writes every particle to the scenario file, overwriting it.
	 */
	@Override
	public void click() {
		
		File file = new File("src//simulation//scenarios", "scenario" + ".txt"); //relative directory
		PrintWriter writer = null;
		
		try {
			writer = new PrintWriter(new FileWriter(file, false));
			
			file.createNewFile();
			
			String input = "";
			
			for(int i = 0; i < list.size(); i++) {
				input += "Particle " + (i + 1) + "\n";
				input += list.get(i) + "\n\n";			
			}
			
			writer.println(input);
			
			System.out.println("saved");
		}
		catch(Exception e) {
			e.printStackTrace();
			System.err.println("Cannot save");
			
		}
		
		finally {
			if(writer != null) {
				writer.close();
				System.out.println("saved");
			}
		}
	}
	
	/**
	 * Handles clicks on the SaveButton.
	 *
	 * IS-A: ActionListener
	 * HAS-A: nothing of its own (uses the button's list)
	 */
	private class SaveListener implements ActionListener
	{		

		/**
		 * Saves when clicked.
		 *
		 * @param e the button click event
		 */
		@Override
		public void actionPerformed(ActionEvent e)
		{
			click();
		}
		
	}
}
