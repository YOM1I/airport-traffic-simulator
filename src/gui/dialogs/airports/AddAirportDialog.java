package gui.dialogs.airports;




import io.Validators;
import gui.util.ShowAlert;
import gui.core.BasicWindows;
import gui.panels.DataPanel;
import gui.panels.MapPanel;

import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.regex.Pattern;

import aerodrom.Aerodrom;

public class AddAirportDialog extends Dialog {

   
    private final Label AirportName = new Label("Airport Name");
    private final TextField AirportNameTextField = new TextField(10);

    private final Label IATA = new Label("IATA");
    private final TextField IATATextField = new TextField(10);

    private final Label X = new Label("X:");
    private final TextField XTextField = new TextField(10);

    private final Label Y = new Label("Y:");
    private final TextField YTextField = new TextField(10);

    private final Label Dummy = new Label("       ");
    private final Label IATA_Error = new Label(" ");
    private final Label Coordinates_Error = new Label(" ");

    private final Button submit = new Button("Submit");

    public Button getSubmit() {
		return submit;
	}

	public AddAirportDialog(Frame owner, Panel data) {
        super(owner, true); // modal


        setTitle("Add Airport");
        setResizable(false);

        buildUI();
        pack();

       
        setLocation(owner.getX() + owner.getWidth()/2 - getWidth()/2,
                    owner.getY() + owner.getHeight()/2 - getHeight()/2);
   
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
        });
        BasicWindows.wireActivity(this); 

        submit.addActionListener(ae -> {
       
           
        	String AirportName_ = AirportNameTextField.getText(); String X_ = XTextField.getText();	
        	String IATA_ = IATATextField.getText();				  String Y_ = YTextField.getText();
        	 	
        	for (int i = 0; i < ((BasicWindows) owner).ListOfAllAirports.size(); i++) {
        	 if (((BasicWindows) owner).ListOfAllAirports.get(i).getJTK().equals(IATA_)) {
        	 	    	
        		 new ShowAlert((Frame) owner, "Error","Aerodrom sa IATA kodom \"" + IATA_ + "\" već postoji.");
        	 	    	
        	 	 return; 
        	 	}
        	 }

        	 	
            DataPanel.addRow(DataPanel.dataAirports, AirportName_, IATA_ , X_, Y_, true);
            
            Aerodrom new_aredorom = new Aerodrom(AirportName_, IATA_, 
        			(double)Double.parseDouble(X_.trim()), (double)Double.parseDouble(Y_.trim()));
            
            MapPanel.addAirport(new_aredorom);
            	
            ((BasicWindows)owner).ListOfAllAirports.add(new_aredorom);
 
            dispose();
           
        });

        setVisible(true);
    }

	private void buildUI() {
        Panel anket = new Panel(new GridLayout(5, 1, 0, 6));

        Panel r1 = new Panel();  r1.add(AirportName); r1.add(AirportNameTextField);
                                 r1.add(IATA);        r1.add(IATATextField);

        Panel r2 = new Panel();  r2.add(Dummy);       r2.add(IATA_Error);

        Panel r3 = new Panel();  r3.add(X);           r3.add(XTextField);
                                 r3.add(Y);           r3.add(YTextField);

        Panel r4 = new Panel();  r4.add(Dummy);       r4.add(Coordinates_Error);

        Panel r5 = new Panel();  r5.add(submit);

        anket.add(r1);
        anket.add(r2);
        anket.add(r3);
        anket.add(r4);
        anket.add(r5);

        add(anket);

        submit.setEnabled(false);

       
        AirportNameTextField.addTextListener(tl -> is_field_empty());
        IATATextField.addTextListener(tl -> is_field_empty());
        XTextField.addTextListener(tl -> is_field_empty());
        YTextField.addTextListener(tl -> is_field_empty());

        IATATextField.addTextListener(tl -> is_valid_IATA());
        XTextField.addTextListener(tl -> is_valid_X());
        YTextField.addTextListener(tl -> is_valid_Y());

    }
private int checkCoordinate(String coordinates) {
        if (coordinates == null) return -2;
        String s = coordinates.trim();
        if (s.isEmpty()) return -2;

        if (!Validators.DECIMAL.matcher(s).matches()) return -2;

        final float value;
        try {
            value = Float.parseFloat(s.replace(',', '.'));
        } catch (NumberFormatException e) {
            return -2;
        }
        if (value < -90 || value > 90) return -1;
        return 0;
    }


    private boolean checkIATA(String iata) {
        if (iata == null) return false;
        String s = iata.trim();
        if (s.length() != 3) return false;
        for (int i = 0; i < 3; i++) {
            char c = s.charAt(i);
            if (c < 'A' || c > 'Z') return false;
        }
        return true;
    }

    private void is_field_empty() {
        boolean ok = !AirportNameTextField.getText().trim().isEmpty()
                  && !IATATextField.getText().trim().isEmpty()
                  && !XTextField.getText().trim().isEmpty()
                  && !YTextField.getText().trim().isEmpty();
        submit.setEnabled(ok);
    }

    private void is_valid_IATA() {
        if (IATATextField.getText().trim().isEmpty()) {
            IATA_Error.setText(" ");
        } else if (!checkIATA(IATATextField.getText())) {
            IATA_Error.setText("INVALID ID");
            IATA_Error.setForeground(Color.RED);
            submit.setEnabled(false);
        } else {
            IATA_Error.setText(" ");
        }
        IATA_Error.revalidate();
    }

    private void is_valid_X() {
        showCoordErrorFor(XTextField.getText());
    }

    private void is_valid_Y() {
        showCoordErrorFor(YTextField.getText());
    }

    private void showCoordErrorFor(String val) {
        if (val.trim().isEmpty()) {
            Coordinates_Error.setText(" ");
        } else {
            int code = checkCoordinate(val);
            if (code == -2) {
                Coordinates_Error.setText("Invalid Coordinates Input");
                Coordinates_Error.setForeground(Color.RED);
                submit.setEnabled(false);
            } else if (code == -1) {
                Coordinates_Error.setText("Coordinates must be in range [-90,90]");
                Coordinates_Error.setForeground(Color.RED);
                submit.setEnabled(false);
            } else {
                Coordinates_Error.setText(" ");
            }
        }
        Coordinates_Error.revalidate();
    }
    

}
