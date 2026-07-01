/**
 *Mitarbeiter-Management-System
 * @author Hasan
 * @version 15.01.2024
 */

 // relevante Imports 
import java.awt.*;
import javax.swing.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;
import java.awt.event.*;
import java.sql.*;

/**
 * Die Klasse MitarbeiterHinzufuegen repräsentiert das Fenster zum Hinzufügen neuer Mitarbeiter.
 * Sie erstellt ein Formular, um neue Mitarbeiterdaten in das System einzugeben.
 * Sie generiert eine zufällige ID für jeden neuen Mitarbeiter und ermöglicht die Eingabe von persönlichen Daten.
 */

public class MitarbeiterHinzufuegen extends JFrame implements ActionListener {
    
     
    //Generiert eine zufällige Zahl
    Random zufällig = new Random();
    int ID = zufällig.nextInt(999999);
    
    // Instanzvariablen für GUI-Komponenten
    // Textfelder für die Eingabe von Mitarbeiterdaten
    JTextField Name, Vorname, Adresse, Telefon, Email, Gehalt;
    // Datumsauswahl für den Geburtstag
    JDateChooser Geburtstag;
    // Dropdown-Menü für den Bildungsabschlus
    JComboBox Bildung;
    // Label für die Mitarbeiter-ID
    JLabel MitarbeiterID;
    // Buttons für das Hinzufügen und Zurückkehren
    JButton hinzufuegen, zuruek;
    
    /**
     * Konstruktor für die MitarbeiterHinzufuegen-Klasse.
     * Initialisiert die GUI-Komponenten und setzt das Fensterlayout.
     */
    MitarbeiterHinzufuegen() {
       // Überschrift des Formulars
        JLabel heading = new JLabel("Mitarbeiter Informationen hinzufügen");
        heading.setBounds(200, 60, 500, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        add(heading);
        
        // Weitere Initialisierung der GUI-Komponenten
        JLabel labelName = new JLabel("Name");
        labelName.setBounds(100, 150, 150, 30);
        labelName.setFont(new Font("serif", Font.PLAIN, 20));
        labelName.setForeground(Color.WHITE);
        add(labelName);
        
        Name = new JTextField();
        Name.setBounds(200, 150, 150, 30);
        Name.setFont(new Font("Arial", Font.PLAIN, 19));
        Name.setForeground(Color.BLACK);
        //Name.setText(" ");
        add(Name);
        
        JLabel labelVorname = new JLabel("Vorname");
        labelVorname.setBounds(450, 150, 150, 30);
        labelVorname.setFont(new Font("serif", Font.PLAIN, 20));
        labelVorname.setForeground(Color.WHITE);
        add(labelVorname);
        
        Vorname = new JTextField();
        Vorname.setBounds(600, 150, 150, 30);
        Vorname.setFont(new Font("Arial", Font.PLAIN, 19));
        Vorname.setForeground(Color.BLACK);
        add(Vorname);
        
        JLabel labelGeburtstag = new JLabel("Geburtstag");
        labelGeburtstag.setBounds(100, 200, 150, 30);
        labelGeburtstag.setFont(new Font("serif", Font.PLAIN, 20));//Overpass
        labelGeburtstag.setForeground(Color.WHITE);
        add(labelGeburtstag);

        Geburtstag = new JDateChooser();
        Geburtstag.setBounds(200, 200, 150, 30);
        Geburtstag.setFont(new Font("Arial", Font.PLAIN, 18));
        Geburtstag.setForeground(Color.BLACK);
        add(Geburtstag);
        
        JLabel labelGehalt = new JLabel("Gehalt");
        labelGehalt.setBounds(450, 200, 150, 30);
        labelGehalt.setFont(new Font("serif", Font.PLAIN, 20));
        labelGehalt.setForeground(Color.WHITE);
        add(labelGehalt);
        
        Gehalt = new JTextField();
        Gehalt.setBounds(600, 200, 150, 30);
        Gehalt.setFont(new Font("Arial", Font.PLAIN, 18));
        Gehalt.setForeground(Color.BLACK);
        Gehalt.setText("€");
        add(Gehalt);
        
        JLabel labelAdresse = new JLabel("Adresse");
        labelAdresse.setBounds(100, 250, 150, 30);
        labelAdresse.setFont(new Font("serif", Font.PLAIN, 20));
        labelAdresse.setForeground(Color.WHITE);
        add(labelAdresse);
        
        Adresse = new JTextField();
        Adresse.setBounds(200, 250, 150, 30);
        Adresse.setFont(new Font("Arial", Font.PLAIN, 15));
        Adresse.setForeground(Color.BLACK);
        add(Adresse);
        
        JLabel labelTelefon = new JLabel("Telefon");
        labelTelefon.setBounds(450, 250, 150, 30);
        labelTelefon.setFont(new Font("serif", Font.PLAIN, 20));
        labelTelefon.setForeground(Color.WHITE);
        add(labelTelefon);
        
        Telefon = new JTextField();
        Telefon.setBounds(600, 250, 150, 30);
        Telefon.setFont(new Font("Arial", Font.PLAIN, 18));
        Telefon.setForeground(Color.BLACK);
        add(Telefon);
        
        JLabel labelEmail = new JLabel("E-Mail");
        labelEmail.setBounds(100, 300, 150, 30);
        labelEmail.setFont(new Font("serif", Font.PLAIN, 20));
        labelEmail.setForeground(Color.WHITE);
        add(labelEmail);
        
        Email = new JTextField();
        Email.setBounds(200, 300, 150, 30);
        Email.setFont(new Font("Arial", Font.PLAIN, 14));
        Email.setForeground(Color.BLACK);
        add(Email);
        
        JLabel labelBildung = new JLabel("höchster Abschluss");
        labelBildung.setBounds(450, 300, 150, 30);
        labelBildung.setFont(new Font("serif", Font.PLAIN, 18));
        labelBildung.setForeground(Color.WHITE);
        add(labelBildung);
        
        String Abschluss[] = {"Hauptschulabschluss", "Realschulabschluss", "Fachhochschulreife", "Abitur", "Bachelor", "Master", "Doktor"}  ;
        Bildung = new JComboBox(Abschluss);
        Bildung.setBounds(600, 300, 150, 30);
        Bildung.setFont(new Font("Arial", Font.PLAIN, 13));
        Bildung.setForeground(Color.BLACK);
        add(Bildung);
        
        // Label und Anzeige der generierten Mitarbeiter-ID
        JLabel labelMitarbeiterID = new JLabel("Mitarbeiter-ID:  ");
        labelMitarbeiterID.setBounds(100, 370, 150, 30);
        labelMitarbeiterID.setSize(200,20);
        labelMitarbeiterID.setFont(new Font("Arial", Font.BOLD, 20));
        labelMitarbeiterID.setForeground(Color.WHITE);
        add(labelMitarbeiterID);

        MitarbeiterID = new JLabel("   " + ID);
        MitarbeiterID.setBounds(220, 370, 150, 30);
        MitarbeiterID.setSize(200,20);
        MitarbeiterID.setFont(new Font("Arial", Font.ITALIC, 20));
        MitarbeiterID.setForeground(Color.WHITE);
        add(MitarbeiterID);
        
        // Button zum Hinzufügen eines neuen Mitarbeiters
        hinzufuegen = new JButton("Mitarbeiter hinzufügen");
        hinzufuegen.setBounds(240, 430, 150, 40);
        hinzufuegen.setSize(199,41);
        hinzufuegen.setFont(new Font("Overpass", Font.BOLD, 15));
        hinzufuegen.setForeground(Color.WHITE);
        hinzufuegen.setBackground(new Color(255, 195, 0));
        hinzufuegen.addActionListener(this);
        add(hinzufuegen);
        
        // Button zum Zurückkehren zum Hauptmenü
        zuruek = new JButton("Zurück");
        zuruek.setBounds(460, 430, 150, 40);
        zuruek.setSize(190,41);
        zuruek.setFont(new Font("Overpass", Font.BOLD, 15));
        zuruek.setForeground(Color.WHITE);
        zuruek.setBackground(new Color(255, 195, 0));
        zuruek.addActionListener(this);
        add(zuruek);

        // Konfiguration des Fensters
        setLayout(null);
        setSize(900, 550);
        setLocation(300, 50);
        getContentPane().setBackground(new Color(0, 29, 61));
        setTitle("Mitarbeiter hinzufügen");
        setVisible(true);
    }
    
     /**
     *  Behandelt die Aktionen, die durch die Buttons ausgelöst werden.
     * Entsprechende Aktionen werden basierend auf der geklickten Schaltfläche durchgeführt.
     * @param ae Das ActionEvent-Objekt, das die Aktion repräsentiert.
     */
    public void actionPerformed(ActionEvent ae) {
       
        if (ae.getSource() == hinzufuegen) {
        // Die Logik zum Hinzufügen der Mitarbeiterinformationen in die Datenbank
            String Name       = this.Name.getText();
            String Vorname    = this.Vorname.getText();
            String Gehalt     = this.Gehalt.getText();
            String Adresse    = this.Adresse.getText();
            String Telefon    = this.Telefon.getText();
            String Email      = this.Email.getText();
            String Bildung    = (String) this.Bildung.getSelectedItem();
            String Geburtstag = ((JTextField) this.Geburtstag.getDateEditor().getUiComponent()).getText();
            String MitarbeiterID = this.MitarbeiterID.getText();
            
             try {
                Statement statement = Connect.getStatement();
                    // SQL-Update-Befehl zum Einfügen der Mitarbeiterdaten
                    String query = "insert into Mitarbeiter values('" + Name + "', '" + Vorname + "', '" + Geburtstag + "', '" + Gehalt + "', '" + Adresse + "', '" + Telefon + "', '" + Email + "', '" + Bildung + "', '"+MitarbeiterID+"')";
                    statement.executeUpdate(query);
                    // Benachrichtigung, dass die Informationen erfolgreich hinzugefügt wurden
                    JOptionPane.showMessageDialog(null, "Informationen erforlgreich hinzugefügt");
                    setVisible(false);
                    new Home();
                } catch (Exception e) {
                         e.printStackTrace();
                     }
                }
                
                else {
                    // Schließen des aktuellen Fensters und Öffnen des Fensters zur Ansicht des Hauptmenüs
                    setVisible(false);
                     new Home();
                }
            };
            
           // Die Hauptmethode, um das Fenster zu starten.
            public static void main(String[] args) {
                new MitarbeiterHinzufuegen();
            }
        }
        
 