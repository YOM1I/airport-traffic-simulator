package gui.dialogs.flights;



import gui.core.Timer;
import gui.panels.DataPanel;
import gui.core.BasicWindows;
import java.awt.Button;
import java.awt.Choice;
import java.awt.Dialog;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import aerodrom.Aerodrom;

public class AddFlightDialog extends Dialog {

	private final Label From = new Label("From:");
    private final Choice FromChoiceShape = new Choice();
	
    private final Label To = new Label("To:");
    private final Choice ToChoiceShape = new Choice();
    
    private final Label Time = new Label("Time:");
    private final Label TimeWriteH = new Label("h");
    private final Label TimeWriteM = new Label("min");
    private final Choice HHChoiceShape = new Choice();
    private final Choice MMChoiceShape = new Choice();
    
    private final Label Duration = new Label("Duration:");
    private final TextField DurationextField = new TextField(3);
    
    private final Button submit = new Button("Submit");
    
    public AddFlightDialog(Frame owner, Panel data, List<Aerodrom> ListOfAllAirports) {
        super(owner, true); 


        
        setTitle("Add Flight");
        setResizable(false);
        
        PrepareFromAndTo(ListOfAllAirports);

        buildUI();
        pack();

        setLocation(owner.getX() + owner.getWidth()/2 - getWidth()/2,
                owner.getY() + owner.getHeight()/2 - getHeight()/2);
       

        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
        });
        
        BasicWindows.wireActivity(this);
        
        submit.addActionListener((al)->{
			
			DataPanel.addRow(DataPanel.dataFlights, FromChoiceShape.getSelectedItem(), 
					ToChoiceShape.getSelectedItem(), HHChoiceShape.getSelectedItem() + ":" + MMChoiceShape.getSelectedItem()
					, DurationextField.getText() + " min", true);
			
            dispose();
       
		});
        addMouseListener(new MouseAdapter() {
    	    public void mousePressed(MouseEvent e) { Timer.touch(); }
    	});
    	addMouseMotionListener(new MouseMotionAdapter() {
    	    public void mouseMoved(MouseEvent e) { Timer.touch(); }
    	});
    	addKeyListener(new java.awt.event.KeyAdapter() {
    	    public void keyPressed(KeyEvent e) { Timer.touch(); }
    	});
       
        setVisible(true);
        
    }


	private void PrepareFromAndTo(List<Aerodrom> listOfAllAirports) {
		FromChoiceShape.add("----------");
		ToChoiceShape.add("----------");
		
		for(int i = 0; i < listOfAllAirports.size(); i++) {
			
			FromChoiceShape.add(listOfAllAirports.get(i).getNaziv());
			ToChoiceShape.add(listOfAllAirports.get(i).getNaziv());
		}
	}


	public Choice getFromChoiceShape() {
		return FromChoiceShape;
	}


	public Choice getToChoiceShape() {
		return ToChoiceShape;
	}


	private void buildUI() {
		
		Panel anket = new Panel(new GridLayout(3, 1, 0, 6));
		
		Panel r1 = new Panel();  r1.add(From); r1.add(FromChoiceShape); r1.add(To);r1.add(ToChoiceShape);
		
		
		Panel r2 = new Panel();  r2.add(Time); 			r2.add(HHChoiceShape);		r2.add(TimeWriteH); 
								 r2.add(MMChoiceShape);	r2.add(TimeWriteM);
								 r2.add(Duration); 		r2.add(DurationextField);  	r2.add(TimeWriteM);
		
		HHChoiceShape.add("--");
		int h = 0;
		for(int i = 0 ; h * 10 + i < 24; i++) {
			
			HHChoiceShape.add(String.valueOf(h) + String.valueOf(i));
			
			if(i == 9) {h++; i = -1;}
		}
		
		MMChoiceShape.add("--");
		h = 0;
		for(int i = 0 ; h * 10 + i < 59; i++) {
			
			MMChoiceShape.add(String.valueOf(h) + String.valueOf(i));
			
			if(i == 9) {h++; i = -1;}
		}
		
		anket.add(r1);
		anket.add(r2);
		anket.add(submit);
		add(anket);
		
		submit.setEnabled(false);
		
		ToChoiceShape.addItemListener((Il)->is_field_empty());
		FromChoiceShape.addItemListener((Il)->is_field_empty());
		HHChoiceShape.addItemListener((Il)->is_field_empty());
		MMChoiceShape.addItemListener((Il)->is_field_empty());
		DurationextField.addTextListener((Il)->is_field_empty());
			
		
	}
	private void is_field_empty() {
        boolean ok = ToChoiceShape.getSelectedItem() != "----------"
                  && FromChoiceShape.getSelectedItem() != "----------"
                  && HHChoiceShape.getSelectedItem() != "--"
                  && MMChoiceShape.getSelectedItem() != "--"
                  && DurationIsValid(DurationextField.getText())
                  && !(FromChoiceShape.getSelectedItem() == ToChoiceShape.getSelectedItem());
        submit.setEnabled(ok);
    }

	private boolean DurationIsValid(String duration) {
		
		if(duration.isEmpty()) return false;
		
		for(int i = 0; i < duration.length(); i++)
			if(duration.charAt(i) < 48 || duration.charAt(i) > 57 ) return false;
			
		
		return true;
	}
    	
    	
}
	
    
    
    
    
    
  
