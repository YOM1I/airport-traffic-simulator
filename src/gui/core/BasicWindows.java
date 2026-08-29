package gui.core;
import aerodrom.Aerodrom;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import java.util.ArrayList;


import gui.dialogs.airports.AddAirportDialog;
import gui.dialogs.airports.UploadAirpotDialog;
import gui.dialogs.airports.DownloadAirpotDialog;
import gui.dialogs.flights.AddFlightDialog;
import gui.panels.DataPanel;
import gui.panels.MapPanel;
public class BasicWindows extends Frame {
	
    public List<Aerodrom> ListOfAllAirports = new ArrayList<>(); 

    Button mainButton = new Button("Main");
    Button dataButton = new Button("Data");


    Button addAirportAddButton = new Button("+Add");
    Button addAirportUploadButton = new Button("+Upload");
    Button addAirportDownloadButton = new Button("+Download");
    
    Button addFlightAddButton  = new Button("+Add");

    
    Choice FromChoice  = null;
    Choice ToChoice  = null;

    public BasicWindows() {
    	

    	setFocusable(true);

        setLocation(420, 130);
        setTitle("Prvi program");

        PopulateWindow(); 
        wireActivity(this);

        new Timer(this).start(); 

        pack();
        setMinimumSize(new Dimension(500, 600));  
        setSize(700, 200);                  
        setVisible(true);
        
        

        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { dispose(); }
        });
        
        
        setVisible(true);
    }


    private void PopulateWindow() {
    	
    	MenuItem q = new MenuItem("Exit       ", new MenuShortcut(KeyEvent.VK_Q));
    	
    	q.addActionListener((ae)->{
    		dispose();
    	});
    	
    	MenuItem e = new MenuItem("Help");
    	
    	Menu file = new Menu("File");
    	file.add(e);
    	file.add(q);
    	
    	MenuBar bar = new MenuBar();
    	bar.add(file);
    	setMenuBar(bar);
    	
        CardLayout cardlayout = new CardLayout();
        Panel main = new Panel(cardlayout);

    
        Panel map = MapPanel.create();  // pravi mapu
        MapPanel.onUserAction = Timer::touch; // ovo moram da provjerim
     
        Panel data = DataPanel.create(addAirportAddButton, addAirportUploadButton, addAirportDownloadButton, addFlightAddButton);
        //pravi data panel

        main.add(map);	
        main.add(data);

       
        add(main, BorderLayout.CENTER);

    
        Panel southPanel = new Panel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        southPanel.setBackground(new Color(211,211,211));
        southPanel.add(mainButton);
        southPanel.add(dataButton);
        add(southPanel, BorderLayout.SOUTH);

 
        mainButton.addActionListener(ae -> cardlayout.next(main));
        dataButton.addActionListener(ae -> cardlayout.previous(main));
        
        mainButton.setEnabled(false);

        mainButton.addActionListener(ae->{
        	
        	dataButton.setEnabled(true);
        	mainButton.setEnabled(false);
        });
        
        dataButton.addActionListener(ae->{
        	
        	dataButton.setEnabled(false);
        	mainButton.setEnabled(true);
        	
        });
        
        
        addFlightAddButton.addActionListener(ae ->new AddFlightDialog(this, data, ListOfAllAirports));
        addAirportAddButton.addActionListener(ae ->new AddAirportDialog(this, data));
        addAirportUploadButton.addActionListener(ae ->new UploadAirpotDialog(this, data));
        addAirportDownloadButton.addActionListener(ae ->new DownloadAirpotDialog(this, data));
        
       
        
        
    }
    public static void wireActivity(Component c) {
        MouseAdapter ma = new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { Timer.touch(); }
            @Override public void mouseReleased(MouseEvent e) { Timer.touch(); }
        };
        MouseMotionAdapter mma = new MouseMotionAdapter() {
            @Override public void mouseMoved(MouseEvent e) { Timer.touch(); }
            @Override public void mouseDragged(MouseEvent e) { Timer.touch(); }
        };
        KeyAdapter ka = new KeyAdapter() {
            @Override public void keyPressed(KeyEvent e) { Timer.touch(); }
        };

        c.addKeyListener(ka);
        c.addMouseListener(ma);
        c.addMouseMotionListener(mma);
        c.addMouseWheelListener(e -> Timer.touch()); 
        c.setFocusable(true);

        if (c instanceof Container cont) {
            for (int i = 0; i < cont.getComponentCount(); i++) {
                wireActivity(cont.getComponent(i));
            }
        }
    }



    public static void main(String[] args) {
        new BasicWindows();
    }
}



