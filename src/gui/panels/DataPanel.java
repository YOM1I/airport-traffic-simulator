package gui.panels;

import java.awt.*;

public class DataPanel {

    private static final int VISIBLE_ROWS_AIRPORTS = 5;
    private static final int VISIBLE_ROWS_FLIGHTS  = 5;

   
    public static Panel dataAirports = new Panel(new GridLayout(0, 1, 0, 4));
    public static Panel dataFlights  = new Panel(new GridLayout(0, 1, 0, 4));

   
    static ScrollPane spAirports, spFlights;
    static Panel airRowsWrapper, fltRowsWrapper;

    public static Panel create(Button addAirportButton, Button addAirportUploadButton, Button addAirportDownloadButton, Button addFlightButton) {
        Panel data = new Panel(new BorderLayout(0, 8));
        data.setBackground(new Color(245,245,245));

        Panel dataUpper = new Panel(new BorderLayout(0, 6));
        dataUpper.setBackground(Color.WHITE);

        Font headerFont = new Font("Dialog", Font.BOLD, 12);
        Font titleFont  = new Font("Dialog", Font.BOLD, 13);

        //Airports!
        Panel east = new Panel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        east.add(addAirportButton);
        east.add(addAirportUploadButton);
        east.add(addAirportDownloadButton);
        
        Panel airportsTitleBar = new Panel(new BorderLayout());
        airportsTitleBar.setBackground(Color.WHITE);
        Label airportsTitle = new Label("Airports", Label.LEFT);
        airportsTitle.setFont(titleFont);
        airportsTitleBar.setLayout(new BorderLayout(8, 8)); 
        airportsTitleBar.add(airportsTitle, BorderLayout.WEST);
        
        
        airportsTitleBar.add(east, BorderLayout.EAST);
        airportsTitleBar.revalidate();
        airportsTitleBar.repaint();


        Panel dataName = new Panel(new GridLayout(1, 4, 8, 0));
        dataName.setBackground(new Color(235,235,235));
        dataName.add(newHeader("Kod",   headerFont));
        dataName.add(newHeader("Naziv", headerFont));
        dataName.add(newHeader("X",     headerFont));
        dataName.add(newHeader("Y",     headerFont));
        dataName.setPreferredSize(new Dimension(0, 22)); 

        dataAirports.setBackground(Color.WHITE);

        // scrlpane
        spAirports = new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);
        airRowsWrapper = new Panel(new BorderLayout());
        airRowsWrapper.add(dataAirports, BorderLayout.NORTH);
        airRowsWrapper.add(new Panel(),  BorderLayout.CENTER); // filler
        spAirports.add(airRowsWrapper);

        // spoljasnji
        Panel airportsHolder = new Panel(new BorderLayout());
        airportsHolder.add(spAirports, BorderLayout.CENTER);

        Panel airportsBody = new Panel(new BorderLayout(0, 4));
        airportsBody.setBackground(Color.WHITE);
        airportsBody.add(dataName,      BorderLayout.NORTH);
        airportsBody.add(airportsHolder,BorderLayout.CENTER);

        Panel airportsWithTitle = new Panel(new BorderLayout(0, 4));
        airportsWithTitle.setBackground(Color.WHITE);
        airportsWithTitle.add(airportsTitleBar, BorderLayout.NORTH);
        airportsWithTitle.add(airportsBody,     BorderLayout.CENTER);

        //Flights!
        Panel flightsTitleBar = new Panel(new BorderLayout());
        flightsTitleBar.setBackground(Color.WHITE);
        Label flightsTitle = new Label("Flights", Label.LEFT);
        flightsTitle.setFont(titleFont);
        flightsTitleBar.add(flightsTitle,    BorderLayout.WEST);
        flightsTitleBar.add(addFlightButton, BorderLayout.EAST);

        Panel dataNameFlights = new Panel(new GridLayout(1, 4, 8, 0));
        dataNameFlights.setBackground(new Color(235,235,235));
        dataNameFlights.add(newHeader("Polazni",  headerFont));
        dataNameFlights.add(newHeader("Dolazni",  headerFont));
        dataNameFlights.add(newHeader("Polazak",  headerFont));
        dataNameFlights.add(newHeader("Trajanje", headerFont));
        dataNameFlights.setPreferredSize(new Dimension(0, 22));

        dataFlights.setBackground(Color.WHITE);

        spFlights = new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);
        fltRowsWrapper = new Panel(new BorderLayout());
        fltRowsWrapper.add(dataFlights, BorderLayout.NORTH);
        fltRowsWrapper.add(new Panel(), BorderLayout.CENTER);  // filler
        spFlights.add(fltRowsWrapper);

        Panel flightsHolder = new Panel(new BorderLayout());
        flightsHolder.add(spFlights, BorderLayout.CENTER);


        Panel flightsBody = new Panel(new BorderLayout(0, 4));
        flightsBody.setBackground(Color.WHITE);
        flightsBody.add(dataNameFlights, BorderLayout.NORTH);
        flightsBody.add(flightsHolder,  BorderLayout.CENTER);

        Panel flightsWithTitle = new Panel(new BorderLayout(0, 4));
        flightsWithTitle.setBackground(Color.WHITE);
        flightsWithTitle.add(flightsTitleBar,   BorderLayout.NORTH);
        flightsWithTitle.add(flightsBody,       BorderLayout.CENTER);

     
        Panel tables2 = new Panel(new GridLayout(2, 1, 0, 12));
        tables2.setBackground(Color.WHITE);
        tables2.add(airportsWithTitle);
        tables2.add(flightsWithTitle);

        dataUpper.add(tables2, BorderLayout.CENTER);
        data.add(dataUpper,    BorderLayout.CENTER);

       
        //refresh(spAirports, dataAirports, true);
        //refresh(spFlights,  dataFlights,  true);

      
        return data;
    }

    private static Label newHeader(String t, Font f) {
        Label l = new Label(t, Label.LEFT);
        l.setFont(f);
        return l;
    }


    public static void addRow(Panel rowsContainer, String c1, String c2, String c3, String c4, boolean relayoutParent) {
        Panel row = new Panel(new GridLayout(1, 4, 8, 4));
        row.setBackground(Color.WHITE);
        row.add(new Label(c1));
        row.add(new Label(c2));
        row.add(new Label(c3));
        row.add(new Label(c4));

        rowsContainer.add(row);
        if(relayoutParent)
        	refresh((ScrollPane) null, rowsContainer, relayoutParent);
    }

    // osvjezavanje
    private static void refresh(ScrollPane sp, Panel rowsContainer, boolean relayoutParent) {
    	
        // osvjezivanje lokalalnog panela
        rowsContainer.validate();
        rowsContainer.repaint();

        // roditelja osvjezavam
        if (relayoutParent) {
            Container p = rowsContainer.getParent();
            while (p != null) { p.validate(); p = p.getParent(); }
        }
    }



}
