package gui.util;


import gui.core.BasicWindows;
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.Panel;
import java.awt.Toolkit;

public class ShowAlert extends Dialog {

    public ShowAlert(Frame owner, String title, String message) {
        super(owner, title, true); 

        setLayout(new BorderLayout(12, 12));

        Label msg = new Label(message);
        add(msg, BorderLayout.CENTER);

        Panel buttons = new Panel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        Button ok = new Button("OK");
        ok.addActionListener(e -> dispose());
        buttons.add(ok);
        add(buttons, BorderLayout.SOUTH);

        pack();
        Toolkit.getDefaultToolkit().beep();

        
        setLocation(
            owner.getX() + owner.getWidth()/2 - getWidth()/2,
            owner.getY() + owner.getHeight()/2 - getHeight()/2
        );

        setResizable(false);

        // zakači reset 
        BasicWindows.wireActivity(this); 
        setVisible(true);
    }
}
