/**
 * Mitarbeiter-Managment-System.
 * @author Hasan
 * @version 15.01.2024
 */

 // relevante Imports 
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

/**
 * Die Klasse MitarbeiterBearbeiten repräsentiert das Fenster zum Bearbeiten von Mitarbeiterinformationen.
 */
public class MitarbeiterBearbeiten extends JFrame implements ActionListener{
    
    JTextField Bildung, Vorname, Adresse, Telefon, tfaadhar, Email, Gehalt, tfdesignation;
    JLabel MitarbeiterID;
    JButton speichern, zuruek;
    String Mitarbeiter_ID;
   
    /**
     * Konstruktor für die MitarbeiterBearbeiten-Klasse.
     * Initialisiert die GUI-Komponenten und setzt das Fensterlayout.
     * @param Mitarbeiter_ID Die Mitarbeiter-ID, die die Daten der Mitarbeiter zuordnet.
     */
    MitarbeiterBearbeiten(String Mitarbeiter_ID) {

        this.Mitarbeiter_ID = Mitarbeiter_ID;

         //  JLabels und JTextFields für die Mitarbeiterinformationen 
        JLabel heading = new JLabel("Mitarbeiter Informationen bearbeiten");
        heading.setBounds(200, 65, 500, 50);
        heading.setFont(new Font("Overpass", Font.BOLD, 28));
        heading.setForeground(Color.WHITE);
        add(heading);
        
        JLabel labelName = new JLabel("Name");
        labelName.setBounds(50, 150, 150, 30);
        labelName.setFont(new Font("serif", Font.BOLD, 20));
        labelName.setForeground(Color.WHITE);
        add(labelName);
        
        JLabel Name = new JLabel();
        Name.setBounds(200, 150, 150, 30);
        Name.setFont(new Font("Arial", Font.BOLD, 20));
        Name.setForeground(Color.WHITE);
        add(Name);
        
        JLabel labelVorname = new JLabel("Vorname");
        labelVorname.setBounds(400, 150, 150, 30);
        labelVorname.setFont(new Font("serif", Font.BOLD, 20));
        labelVorname.setForeground(Color.WHITE);
        add(labelVorname);
        
       JLabel Vorname = new JLabel();
        Vorname.setBounds(600, 150, 150, 30);
        Vorname.setFont(new Font("Arial", Font.BOLD, 20));
        Vorname.setForeground(Color.WHITE);
        add(Vorname);
        
        JLabel labelGeburtstag = new JLabel("Geburtstag");
        labelGeburtstag.setBounds(50, 200, 150, 30);
        labelGeburtstag.setFont(new Font("serif", Font.BOLD, 20));
        labelGeburtstag.setForeground(Color.WHITE);
        add(labelGeburtstag);
        
        JLabel Geburtstag = new JLabel();
        Geburtstag.setBounds(200, 200, 150, 30);
        Geburtstag.setFont(new Font("serif", Font.BOLD, 20));
        Geburtstag.setForeground(Color.WHITE);
        add(Geburtstag);
        
        JLabel labelGehalt = new JLabel("Gehalt");
        labelGehalt.setBounds(400, 200, 150, 30);
        labelGehalt.setFont(new Font("serif", Font.BOLD, 20));
        labelGehalt.setForeground(Color.WHITE);
        add(labelGehalt);
        
        Gehalt = new JTextField();
        Gehalt.setBounds(600, 200, 150, 30);
        Gehalt.setFont(new Font("Arial", Font.PLAIN, 18));
        Gehalt.setForeground(Color.BLACK);
        Gehalt.setText("€");
        add(Gehalt);
        
        JLabel labelAdresse = new JLabel("Adresse");
        labelAdresse.setBounds(50, 250, 150, 30);
        labelAdresse.setFont(new Font("serif", Font.BOLD, 20));
        labelAdresse.setForeground(Color.WHITE);
        add(labelAdresse);
        
        Adresse = new JTextField();
        Adresse.setBounds(200, 250, 150, 30);
        Adresse.setFont(new Font("Arial", Font.PLAIN, 15));
        Adresse.setForeground(Color.BLACK);
        add(Adresse);
        
        JLabel labelTelefon = new JLabel("Telefon");
        labelTelefon.setBounds(400, 250, 150, 30);
        labelTelefon.setFont(new Font("serif", Font.BOLD, 20));
        labelTelefon.setForeground(Color.WHITE);
        add(labelTelefon);
        
        Telefon = new JTextField();
        Telefon.setBounds(600, 250, 150, 30);
        Telefon.setFont(new Font("Arial", Font.PLAIN, 18));
        Telefon.setForeground(Color.BLACK);
        add(Telefon);
        
        JLabel labelEmail = new JLabel("E-Mail");
        labelEmail.setBounds(50, 300, 150, 30);
        labelEmail.setFont(new Font("serif", Font.BOLD, 20));
        labelEmail.setForeground(Color.WHITE);
        add(labelEmail);
        
        Email = new JTextField();
        Email.setBounds(200, 300, 150, 30);
        Email.setFont(new Font("Arial", Font.PLAIN, 14));
        Email.setForeground(Color.BLACK);
        add(Email);
        
        JLabel labelBildung = new JLabel("höchster Abschluss");
        labelBildung.setBounds(400, 300, 150, 30);
        labelBildung.setFont(new Font("serif", Font.BOLD, 18));
        labelBildung.setForeground(Color.WHITE);
        add(labelBildung);
        
        Bildung = new JTextField();
        Bildung.setBounds(600, 300, 150, 30);
        Bildung.setFont(new Font("Arial", Font.PLAIN, 13));
        Bildung.setForeground(Color.BLACK);
        add(Bildung);
        
        JLabel labelMitarbeiterID = new JLabel("Mitarbeiter-ID: ");
        labelMitarbeiterID.setBounds(50, 400, 150, 30);
        labelMitarbeiterID.setFont(new Font("Arial", Font.BOLD, 20));
        labelMitarbeiterID.setForeground(Color.WHITE);
        add(labelMitarbeiterID);
        
        MitarbeiterID = new JLabel();
        MitarbeiterID.setBounds(170, 400, 150, 30);
        MitarbeiterID.setFont(new Font("Arial", Font.ITALIC, 20));
        MitarbeiterID.setForeground(Color.WHITE);
        add(MitarbeiterID);
        
       try {
           // Connect connection = new Connect();
           Statement statement = Connect.getStatement();
           // SQL-Update-Befehl zum konditionierten Anzeigen von Mitarbeiterdaten
            String query = "select * from Mitarbeiter where MitarbeiterID = '"+Mitarbeiter_ID+"'";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next()) {
                Name.setText(resultSet.getString("Name"));
                Vorname.setText(resultSet.getString("Vorname"));
                Geburtstag.setText(resultSet.getString("Geburtstag"));
                Adresse.setText(resultSet.getString("Adresse"));
                Gehalt.setText(resultSet.getString("Gehalt"));
                Telefon.setText(resultSet.getString("Telefon"));
                Email.setText(resultSet.getString("Email"));
                Bildung.setText(resultSet.getString("Bildung"));
                MitarbeiterID.setText(resultSet.getString("MitarbeiterID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Schaltflächen für das Speichern und Zurückkehren
        speichern = new JButton("Speichern");
        speichern.setBounds(250, 550, 150, 40);
        speichern.addActionListener(this);
        speichern.setBackground(new Color(255, 195, 0));
        speichern.setFont(new Font("Arial", Font.BOLD, 16));
        speichern.setForeground(Color.WHITE);
        add(speichern);
        
        zuruek = new JButton("Zurück");
        zuruek.setBounds(450, 550, 150, 40);
        zuruek.addActionListener(this);
        zuruek.setBackground(new Color(255, 195, 0));
        zuruek.setFont(new Font("Arial", Font.BOLD, 16));
        zuruek.setForeground(Color.WHITE);
        add(zuruek);

       // das Layout, Hintergrundfarbe und Größe des Fensters
        setLayout(null);
        setLayout(null);
        getContentPane().setBackground(new Color(0, 29, 61));
        setSize(900, 700);
        setLocation(300, 50);
        setTitle("Mitarbeiter Informationen aktualisieren");
        setVisible(true);
    }
    
    /**
     * Die actionPerformed-Methode wird aufgerufen, wenn eine Schaltfläche geklickt wird.
     * Entsprechende Aktionen werden basierend auf der geklickten Schaltfläche durchgeführt.
     * @param ae Das ActionEvent-Objekt, das die Aktion repräsentiert.
     */
    public void actionPerformed(ActionEvent ae) {
        // Hier wird die Logik implementiert, um die geänderten Mitarbeiterinformationen zu speichern
        if (ae.getSource() == speichern) {
            //String Vorname     = this.Vorname.getText(); 
            // Beispiel: Aktualisierung des Gehalts in der Datenbank
            String Gehalt      = this.Gehalt.getText();
            String Adresse     = this.Adresse.getText();
            String Telefon     = this.Telefon.getText();
            String Email       = this.Email.getText();
            String Bildung     = this.Bildung.getText();

            try {
                Statement statement = Connect.getStatement();
                // SQL-Update-Befehl zum Aktualisieren der Mitarbeiterdaten                
                statement.executeUpdate("update Mitarbeiter set  Gehalt = '" + Gehalt + "', Adresse = '" + Adresse + "', Telefon = '" + Telefon + "', Email =  '" + Email + "', Bildung = '" + Bildung + "' where MitarbeiterID = '" + Mitarbeiter_ID + "'");
                // Benachrichtigung, dass die Informationen erfolgreich aktualisiert wurden
                JOptionPane.showMessageDialog(null, "Informationen erfolgreich aktualisiert");
                setVisible(false);
                new MitarbeiterAnsehen();
            // Fehlerbehandlung und Benachrichtigung des Benutzers
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Fehler beim Aktualisieren der Informationen: " + e.getMessage());
            }
        } else {
            // Logik, um zum Fenster MitarbeiterAnsehen zurückzukehren, ohne Änderungen zu speichern
            setVisible(false);
            new MitarbeiterAnsehen();
        }
    }

    //Die Hauptmethode, um das Fenster zu starten.
    public static void main(String[] args) {
        new MitarbeiterBearbeiten("");
    }
}