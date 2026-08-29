package gui.panels;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

import aerodrom.Aerodrom;

public class MapPanel {

    private static int markerSize = 14;
    private static double scale    = 3.0;      // px 

    // granice
    private static double worldMaxAbsX = 100.0;
    private static double worldMaxAbsY = 100.0;

    
    private static final Panel root       = new Panel(new BorderLayout());
    private static final Panel sideList   = new Panel(new GridLayout(0, 1, 0, 6)); // redovi jedan ispod drugog
    private static final ScrollPane sideSP= new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);
    private static final Panel sideWrap = new Panel(new BorderLayout());


    // lista boxvoa
    private static final List<Aerodrom> airports = new ArrayList<>();
    private static final List<Checkbox> boxes    = new ArrayList<>();

    // treperenje i selekcija
    private static Aerodrom selected = null;

    // hook tajmera
    public static Runnable onUserAction = null;
    private static void userAction() { if (onUserAction != null) onUserAction.run(); }
 
    private static volatile boolean blink = false;      // već postoji, ali neka bude volatile
    private static Thread blinkThread = null;           // umesto java.util.Timer


    //glavna mapa
    private static final Canvas map = new Canvas() {
        @Override public void paint(Graphics g) {
            Dimension d = getSize();
            int cx = d.width / 2;
            int cy = d.height / 2;

            // pozadina + okvir + ose
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, d.width, d.height);
      
            g.setColor(Color.LIGHT_GRAY);
            g.drawRect(0, 0, d.width-1, d.height-1);
            g.drawLine(0, cy, d.width, cy);   // X osa
            g.drawLine(cx, 0, cx, d.height);  // Y osa

            int half = markerSize / 2;

            for (int i = 0; i < airports.size(); i++) {
                if (!boxes.get(i).getState()) continue;
                Aerodrom a = airports.get(i);
                
                int sx = (int) Math.round(cx + a.getX() * scale);
                int sy = (int) Math.round(cy - a.getY() * scale);
             

                g.setColor(a == selected && blink ? Color.RED : Color.GRAY );
                
                g.fillRect(sx - half, sy - half, markerSize, markerSize);
                
                
                g.setColor(Color.DARK_GRAY);
                g.drawString(a.getJTK(), sx + half + 4, sy - 2);
            }
        }
        @Override public void update(Graphics g) { paint(g); } // bez brisanja pozadine (manje flicker-a)
    };


    public static Panel create() {
        
        sideList.setBackground(new Color(255, 220, 220)); // spsiak u Scrollapnu
        sideSP.add(sideList);
        
        sideWrap.add(sideList, BorderLayout.NORTH); //lista pri vrhu
        sideSP.add(sideWrap);
        
        sideSP.setPreferredSize(new Dimension(220, 200));

        // auto-scale na promenu veličine mape
        map.addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) {
                autoScaleToWorld();
                map.repaint();
            }
        });

        // event-i → userAction (idle “touch”)
        map.setFocusable(true);
        map.addMouseListener(new MouseAdapter() {
            @Override public void mousePressed(MouseEvent e) { userAction(); }
            @Override public void mouseClicked(MouseEvent e) {
                Aerodrom hit = hitAt(e.getX(), e.getY());
                setSelected(hit == selected ? null : hit);
                userAction();
            }
        });
        map.addMouseMotionListener(new MouseMotionAdapter() {
            @Override public void mouseMoved(MouseEvent e)  { userAction(); }
            @Override public void mouseDragged(MouseEvent e){ userAction(); }
        });
        map.addMouseWheelListener(e -> userAction());
        map.addKeyListener(new KeyAdapter() { @Override public void keyPressed(KeyEvent e) { userAction(); }});
        sideSP.addMouseWheelListener(e -> userAction());

        root.removeAll();
        root.add(map,   BorderLayout.CENTER);
        root.add(sideSP,BorderLayout.EAST);

        // prvi fit kad se layout izračuna
        EventQueue.invokeLater(() -> { autoScaleToWorld(); map.repaint(); });

        return root;
    }


    public static void addAirport(Aerodrom a) {
        if (a == null) return;

        airports.add(a);

        Checkbox cb = new Checkbox(a.getJTK() + " " + a.getNaziv() + "  (" + (int)a.getX() + "," + (int)a.getY() + ")", true);
        boxes.add(cb);

        // jedan red u listi (GridLayout ga sam rasporedi)
        Panel row = new Panel(new BorderLayout(6, 6));
        row.setBackground(sideList.getBackground());
        row.add(cb, BorderLayout.CENTER);
        sideList.add(row);

        cb.addItemListener(ev -> {
            if (!cb.getState() && a == selected) setSelected(null);
            map.repaint();
            userAction();
        });

        // refresh bez skakanja
        sideList.validate(); sideList.repaint();
        sideSP.validate();

        
        autoScaleToWorld();
        map.repaint();
    }

    public static void addAirports(List<Aerodrom> list) {
        if (list == null) return;
        for (Aerodrom a : list) addAirport(a);
        autoScaleToWorld(); map.repaint();
    }

    public static void syncAirports(List<Aerodrom> list) {
        setSelected(null);
        sideList.removeAll();
        airports.clear();
        boxes.clear();

        if (list != null) for (Aerodrom a : list) addAirport(a);

        sideList.validate(); sideList.repaint();
        sideSP.validate();
        autoScaleToWorld(); map.repaint();
    }

    //selekcija - treperenje 
    private static void setSelected(Aerodrom a) {
        selected = a;
        if (selected == null) stopBlink();
        else startBlink();
        map.repaint();
    }


    private static void startBlink() {
        stopBlink();                
        blink = true;

        blinkThread = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
             
                    blink = !blink;
                 
                    EventQueue.invokeLater(() -> {
                        map.repaint();
                        userAction();
                    });

           
                    Thread.sleep(400);
                }
            } catch (InterruptedException ie) {
             
            } finally {
             
                blink = false;
                EventQueue.invokeLater(map::repaint);
            }
        }, "BlinkThread");

        blinkThread.setDaemon(true); 
        blinkThread.start();
    }

    private static void stopBlink() {
        if (blinkThread != null) {
            blinkThread.interrupt();
            blinkThread = null;
        }
        blink = false;
    }


    // pogodak kvadrata (centirani)
    private static Aerodrom hitAt(int mx, int my) {
        int cx = map.getWidth()/2, cy = map.getHeight()/2;
        int half = markerSize / 2;

        for (int i = 0; i < airports.size(); i++) {
            if (!boxes.get(i).getState()) continue;
            Aerodrom a = airports.get(i);
            int sx = (int) Math.round(cx + a.getX() * scale);
            int sy = (int) Math.round(cy - a.getY() * scale);
            if (mx >= sx - half && mx <= sx + half && my >= sy - half && my <= sy + half)
                return a;
        }
        return null;
    }

    // --- fit na fiksne granice sveta (0,0 je centar) ---
    private static void autoScaleToWorld() {
        Dimension d = map.getSize();
        if (d.width <= 0 || d.height <= 0) return;

        int pad = Math.max(10, markerSize * 2);
        double halfW = Math.max(1, d.width  / 2.0 - pad);
        double halfH = Math.max(1, d.height / 2.0 - pad);

        double sx = halfW / Math.max(1e-9, worldMaxAbsX);
        double sy = halfH / Math.max(1e-9, worldMaxAbsY);

        scale = Math.max(0.1, Math.min(sx, sy));
    }


}
