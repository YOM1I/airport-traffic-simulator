package gui.dialogs.airports;





import io.MyFileReader;
import io.Validators;
import gui.util.ShowAlert;
import gui.core.BasicWindows;
import gui.panels.DataPanel;
import gui.panels.MapPanel;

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
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.*;

import aerodrom.Aerodrom;

public class UploadAirpotDialog extends Dialog {


  
	private Label filename = new Label ("File:");
	private TextField filenameTextbox = new TextField (50);
	private Button submit = new Button("Submit");

	public UploadAirpotDialog(Frame owner, Panel data) {
        super(owner, true); // modal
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
				
				Pattern P = Validators.AIRPORT_LINE;
List<String> list = MyFileReader.readFile(owner, filenameTextbox.getText());
			
				lab: 
				for (int i = 1; i < list.size(); i++) {
					String line = list.get(i);
					Matcher m = P.matcher(line);

				    if (m.matches()) {
						String[] parts = line.split("\\|", -1);

						String AirportName_ = parts[0].trim();
						String IATA_        = parts[1].trim();
					    String X_           = parts[2].trim();
						String Y_           = parts[3].trim();

						for (int j = 0; j < ((BasicWindows) owner).ListOfAllAirports.size(); j++) {
							
							if (((BasicWindows) owner).ListOfAllAirports.get(j).getJTK().equals(IATA_)) {
							   
								new ShowAlert((Frame) owner, "Error",  "Aerodrom sa IATA kodom \"" + IATA_ + "\" već postoji.");	  
								DataPanel.dataAirports.validate();
						     
								continue lab; 
								} 
						}
						        
		
						DataPanel.addRow(DataPanel.dataAirports, AirportName_, IATA_ , X_, Y_,(i == list.size() -1) ? true: false);
						Aerodrom new_aredorom = new Aerodrom(AirportName_, IATA_, 
			        			(double)Double.parseDouble(X_.trim()), (double)Double.parseDouble(Y_.trim()));
			            
						MapPanel.syncAirports(((BasicWindows)owner).ListOfAllAirports);

						
						((BasicWindows)owner).ListOfAllAirports.add(new_aredorom);
					
					}
				    
					else {
						new ShowAlert((Frame) owner,"Error", "Invalid input: \"" + list.get(i) + "\" ");
						DataPanel.dataAirports.revalidate();
						continue lab;
					}
					
				    dispose();
				}
			} 
		catch (IOException e) {
				//dispose();
			}
			
		});
   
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
