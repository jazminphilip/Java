package simulation.buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.swing.JButton;

import simulation.Particle;

/**
 * Purpose: The reponsibility of SaveButton is ...
 *
 * SaveButton is-a ...
 * SaveButton is ...
 */
public class SaveButton extends JButton
{
	private final ArrayList<Particle> list;
	private final String buttonText = "Save";
	
	public SaveButton(ArrayList<Particle> list) {
		super();
		this.list = list;
		this.setText(buttonText);
		this.addActionListener(new SaveListener());
	}
	
	private class SaveListener implements ActionListener
	{
		public void save() {
			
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
				}
			}
		}

		@Override
		public void actionPerformed(ActionEvent e)
		{
			save();
			System.out.println("saved");
			
		}
		
	}
}
