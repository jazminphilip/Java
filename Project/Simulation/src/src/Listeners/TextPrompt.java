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
* Version: 2026-12-13
*/
package src.Listeners;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Purpose: The reponsibility of TextPrompt is ...
 *
 * TextPrompt is-a ...
 * TextPrompt is ...
 */
public class TextPrompt extends JLabel implements FocusListener, DocumentListener
{
	 public enum Show
	    {
	        ALWAYS,
	        FOCUS_GAINED,
	        FOCUS_LOST;
	    }

	 private JTextField box = null;
	 
	 public TextPrompt(String text, JTextField box)
	    {
	        this.box = box;
	        
	        this.setText(text);
	        
	        this.setForeground(Color.GRAY);
	        
	        box.setLayout(new BorderLayout());
	        
	        box.add(this);
	        
	        box.getDocument().addDocumentListener(this);
		 
	    }

	@Override
	public void insertUpdate(DocumentEvent e)
	{
		setVisible(false);
		
	}

	@Override
	public void removeUpdate(DocumentEvent e)
	{
		//if there is no text in the box, then the text under will show
		setVisible(box.getText().isEmpty());
		
	}

	@Override
	public void changedUpdate(DocumentEvent e)
	{
		// TODO Auto-generated method stub
		
	}

	@Override
	public void focusGained(FocusEvent e)
	{
		// TODO Auto-generated method stub
		
	}

	@Override
	public void focusLost(FocusEvent e)
	{
		// TODO Auto-generated method stub
		
	}
	
}
