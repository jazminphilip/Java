package simulation.listeners;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class TextPrompt extends JLabel implements FocusListener, DocumentListener
{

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
		
	}

	@Override
	public void focusGained(FocusEvent e)
	{
		
	}

	@Override
	public void focusLost(FocusEvent e)
	{
		
	}
	
}
