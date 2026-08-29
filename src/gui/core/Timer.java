package gui.core;

import java.awt.*;

public class Timer extends Thread {


    private static volatile long lastActivity = System.currentTimeMillis();

    private final Frame owner;
    private final int timeoutSec = 60;
    private final int warnSec = 5;

    public static void touch() { 
        lastActivity = System.currentTimeMillis();
    }

    public Timer(Frame owner) {
        this.owner = owner;
        setDaemon(true); 
    }

    @Override
    public void run() {
        try {
            boolean warned = false;
            while (true) {
                long idle = (System.currentTimeMillis() - lastActivity) / 1000;

                if (idle >= timeoutSec) {  
                	
                    owner.dispose();
                    break;
                }

                if (!warned && idle >= timeoutSec - warnSec) {
                    warned = true;
                    showWarning();         
                }

                
                if (warned && (System.currentTimeMillis() - lastActivity) / 1000 < timeoutSec - warnSec) {
                    warned = false;
                }

                Thread.sleep(200);
            }
        } catch (InterruptedException ignored) {}
    }

   
    private void showWarning() {
        final Dialog d = new Dialog(owner, "Neaktivnost", true);
        d.setLayout(new BorderLayout(8, 8));

        final Label lbl = new Label("Preostalo je još " + warnSec + " sekundi.");
        d.add(lbl, BorderLayout.CENTER);

        Panel buttons = new Panel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        Button cont = new Button("Continue");
        Button leave  = new Button("Exit");
        buttons.add(cont);
        buttons.add(leave);
        d.add(buttons, BorderLayout.SOUTH);

        d.pack();
        d.setLocation(
            owner.getX() + owner.getWidth()/2 - d.getWidth()/2,
            owner.getY() + owner.getHeight()/2 - d.getHeight()/2
        );
        d.setResizable(false);

      
        Thread t = new Thread(() -> {
            try {
                for (int r = warnSec; r >= 0; r--) {
                    lbl.setText("Preostalo je još " + r + " sekundi.");
              
                    if ((System.currentTimeMillis() - lastActivity) / 1000 < timeoutSec - warnSec) {
                        d.dispose();
                        break;
                    }
                    if (r == 0) d.dispose();
                    Thread.sleep(1000);
                }
            } catch (InterruptedException ignored) {}
        });
        t.setDaemon(true);
        t.start();

        cont.addActionListener(e -> {  
            lastActivity = System.currentTimeMillis();
            d.dispose();
        });
        leave.addActionListener(e -> {  
            owner.dispose();
            d.dispose();
        });

        d.setVisible(true);
    }
}
