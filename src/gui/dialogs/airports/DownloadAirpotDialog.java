package gui.dialogs.airports;



import io.MyFileWriter;
import gui.core.BasicWindows;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.*;

import aerodrom.Aerodrom;

public class DownloadAirpotDialog extends Dialog {
	
	private Label filename = new Label ("Filename:");
	private TextField filenameTextbox = new TextField (50);
	private Button submit = new Button("Submit");

	public DownloadAirpotDialog(Frame owner, Panel data) {
        super(owner, true); 
        setTitle("Add Airport");
        setResizable(false);

        buildUI();
        pack();

    
        setLocation(owner.getX() + owner.getWidth()/2 - getWidth()/2,
                    owner.getY() + owner.getHeight()/2 - getHeight()/2);
        
        
        filenameTextbox.addTextListener((av)->{
			
			if(!filenameTextbox.getText().isEmpty())
				submit.setEnabled(true);
			
			
		});
        
        BasicWindows.wireActivity(this);
		
		submit.addActionListener((al)->{
			
			
				try {
				MyFileWriter.writeAirports(filenameTextbox.getText(), ((BasicWindows)owner).ListOfAllAirports);
				
				dispose();
				}
				catch (IOException e) {
					//dispose();
				}
		});
		
		 BasicWindows.wireActivity(this);
		 
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
        });
        setVisible(true);
    }

	private void buildUI() {
		
		Panel Backgound = new Panel(new BorderLayout());
		Panel FileInput = new Panel();
		
		FileInput.add(filename); FileInput.add(filenameTextbox);
		Backgound.add(FileInput, BorderLayout.CENTER);
		Backgound.add(submit, BorderLayout.SOUTH);
		
		submit.setEnabled(false);
		
		
		
		add(Backgound);
		
	}
	
}

