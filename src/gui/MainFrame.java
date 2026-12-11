package gui;

import javax.swing.*;
import java.awt.event.ActionListener;

@SuppressWarnings("FieldCanBeLocal")
public class MainFrame extends JFrame {
    private JPanel outerPanel;
    private JPanel bottomPanel;
    private JButton quitButton;
    private JButton resetButton;
    private JButton creditsButton;

    public MainFrame(){
        super();
        this.setContentPane(outerPanel);
        this.setSize(800,600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Sequences");

        quitButton.addActionListener(quitAction);
    }

    //-------  Actions -------//
    private final ActionListener quitAction= e-> {
      this.dispose();
    };
}
