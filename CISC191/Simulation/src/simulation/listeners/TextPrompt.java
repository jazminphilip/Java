package simulation.listeners;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Gray placeholder text shown inside an empty text box.
 *
 * IS-A: JLabel, FocusListener, DocumentListener
 * HAS-A: JTextField
 *
 * @author Philip Jazmin
 */
public class TextPrompt extends JLabel implements FocusListener, DocumentListener
{

	 private JTextField box = null;
	 
	 /**
	  * Adds the placeholder to a text box.
	  *
	  * @param text the placeholder text
	  * @param box the box to label
	  */
	 public TextPrompt(String text, JTextField box)
	    {
	        this.box = box;
	        
	        this.setText(text);
	        
	        this.setForeground(Color.GRAY);
	        
	        box.setLayout(new BorderLayout());
	        
	        box.add(this);
	        
	        box.getDocument().addDocumentListener(this);
		 
	    }

	/**
	 * Hides the placeholder when text is typed.
	 *
	 * @param e the event
	 */
	@Override
	public void insertUpdate(DocumentEvent e)
	{
		setVisible(false);
		
	}

	/**
	 * Shows the placeholder again if the box is empty.
	 *
	 * @param e the event
	 */
	@Override
	public void removeUpdate(DocumentEvent e)
	{
		//if there is no text in the box, then the text under will show
		setVisible(box.getText().isEmpty());
		
	}

	/**
	 * Not used.
	 *
	 * @param e the event
	 */
	@Override
	public void changedUpdate(DocumentEvent e)
	{
		
	}

	/**
	 * Not used.
	 *
	 * @param e the event
	 */
	@Override
	public void focusGained(FocusEvent e)
	{
		
	}

	/**
	 * Not used.
	 *
	 * @param e the event
	 */
	@Override
	public void focusLost(FocusEvent e)
	{
		
	}
	
}
