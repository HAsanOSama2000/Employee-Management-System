/**
 *Mitarbeiter-Management-System
 * @author Hasan
 * @version 15.01.2024
 */

 // relevante Imports 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Die Klasse Home repräsentiert das Hauptfenster des Mitarbeiter-Management-Systems.
 * Sie ermöglicht dem Benutzer, verschiedene Aktionen wie das Hinzufügen, Ansehen 
 * und Löschen von Mitarbeitern durchzuführen.
 *  Sie erbt von JFrame und implementiert das ActionListener-Interface, um auf Benutzeraktionen reagieren zu können.
 */
public class Home extends JFrame implements ActionListener{

    /**
     * Die Schaltflächen für verschiedene Aktionen im System.
     */
    JButton MitarbeiterAnsehen, MitarbeiterHinzufuegen, MitarbeiterBearbeiten, MitarbeiterLoeschen;
    
    /**
     * Konstruktor für die Home-Klasse.
     * Initialisiert die GUI-Komponenten und setzt das Fensterlayout.
     */
      Home() {
        
        // Überschrift des Hauptfensters
        
        JLabel heading = new JLabel("Mitarbeiter-Management-System");
        heading.setBounds(220, 200, 520, 40);
        heading.setFont(new Font("Overpass", Font.BOLD, 32));
        heading.setForeground(new Color(248, 249, 250));
        heading.setBackground(Color.GRAY);
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setVerticalAlignment(JLabel.CENTER);
      add(heading);

      // GUI-Komponenten initialisieren
       // Button zum Hinzufügen von Mitarbeitern
        MitarbeiterHinzufuegen = new JButton("Mitarbeiter hinzufügen");
        MitarbeiterHinzufuegen.setBounds(500, 270, 150, 40);
        MitarbeiterHinzufuegen.setFont(new Font("Overpass", Font.BOLD, 17));
        MitarbeiterHinzufuegen.setSize(220,60);
        MitarbeiterHinzufuegen.setForeground(Color.WHITE);
        MitarbeiterHinzufuegen.setBackground(new Color(255, 195, 0));
        MitarbeiterHinzufuegen.setHorizontalAlignment(JButton.CENTER);
        MitarbeiterHinzufuegen.setVerticalAlignment(JButton.CENTER);
        MitarbeiterHinzufuegen.addActionListener(this);
        add(MitarbeiterHinzufuegen);
        
        // Button zum Ansehen von Mitarbeitern
        MitarbeiterAnsehen = new JButton("Mitarbeiter ansehen");
        MitarbeiterAnsehen.setBounds(370,355, 150, 40);
        MitarbeiterAnsehen.setFont(new Font("Overpass", Font.BOLD, 18));
        MitarbeiterAnsehen.setSize(210,65);
        MitarbeiterAnsehen.setForeground(Color.WHITE);
        MitarbeiterAnsehen.setBackground(new Color(255, 195, 0));
        MitarbeiterAnsehen.addActionListener(this);
        add(MitarbeiterAnsehen);

       // Button zum Löschen von Mitarbeitern
        MitarbeiterLoeschen = new JButton("Mitarbeiter löschen");
        MitarbeiterLoeschen.setBounds(250,270, 150, 40);
        MitarbeiterLoeschen.setFont(new Font("Overpass", Font.BOLD, 18));
        MitarbeiterLoeschen.setSize(200,60);
        MitarbeiterLoeschen.setForeground(Color.WHITE);
        MitarbeiterLoeschen.setBackground(new Color(255, 195, 0));
        MitarbeiterLoeschen.addActionListener(this);
        add(MitarbeiterLoeschen);                                                                                                
        // Konfiguration des Hauptfensters
        // Fenstereigenschaften setzen
        setLayout(null); 
        setSize(900, 700);;
        setLocation(300, 50);
        setResizable(false);
        setTitle("Home");
        setVisible(true);
        setBackground(	Color.BLACK);
        setForeground(Color.GREEN);
        getContentPane().setBackground(new Color(0, 29, 61));
        //pack(); 
    }
    
    /**
     * Diese Methode wird aufgerufen, wenn ein Button angeklickt wird.
     * Entsprechende Aktionen werden basierend auf dem angeklickten Button durchgeführt.
     * @param ae Das ActionEvent-Objekt, das die Aktion repräsentiert.
     */
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == MitarbeiterHinzufuegen) {
            setVisible(false);
            new MitarbeiterHinzufuegen();
        } else if (ae.getSource() == MitarbeiterAnsehen) {
            setVisible(false);
            new MitarbeiterAnsehen();
        } else {
            setVisible(false);
            new MitarbeiterLoeschen();
        }
    }

   // Der Hauptmethode, um das Programm zu starten.
    public static void main(String[] args) {
        new Home();
    }
}