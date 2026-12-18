package gui;

import sequences.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;;

@SuppressWarnings("FieldCanBeLocal")
public class MainFrame extends JFrame {
    private JPanel outerPanel;
    private JPanel bottomPanel;
    private JButton quitButton;
    private JButton resetButton;
    private JButton creditsButton;
    private JPanel sequencePanel;
    private JPanel controlPanel;
    private JPanel sqElementsPanel;
    private JButton showElementsButton;
    private JButton saveToFileButton;
    private JButton decomposeButton;
    private JButton sumButton;
    private JTextArea textArea1;
    private JComboBox<Sequence> sequenceComboBox;
    private JButton selectButton;
    private JTextField maxTextField;
    private JButton changeButton;

    public MainFrame(){
        super();
        this.setContentPane(outerPanel);
        this.setSize(800,600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Sequences");
        initLook();
        quitButton.addActionListener(quitAction);
        creditsButton.addActionListener(this::creditsAction);
    }

    private void initLook(){
        maxTextField.setColumns(10);
        sequenceComboBox.setModel(new DefaultComboBoxModel<>(
                new Sequence[] {
                        new Integers(),
                        new Squares(),
                        new Primes(),
                        new Fibonacci()
                }
        ));
    }

    //-------  Actions -------//

    private void creditsAction(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Developed by MS");
    }

    private final ActionListener quitAction= e-> {
      this.dispose();
    };
}
