/**
 * Mitarbeiter-Managment-System.
 * @author Hasan
 * @version 15.01.2024
 */

// relevante Imports 
import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

/**
 * Die Klasse MitarbeiterAnsehen repräsentiert das Fenster zur Anzeige von
 * Mitarbeiterinformationen.
 * Sie erbt von JFrame und implementiert das ActionListener-Interface, um auf
 * Benutzeraktionen reagieren zu können.
 */

public class MitarbeiterAnsehen extends JFrame implements ActionListener {
    // Tabelle für die Anzeige der Mitarbeiterdaten
    JTable Tabelle;
    // Auswahlbox für die Mitarbeiter-IDs
    Choice MitarbeiterID;
    // Schaltflächen für verschiedene Aktionen
    JButton suchen, drucken, bearbeiten, zuruek, ZeigeAlle;

    /**
     * Konstruktor für die MitarbeiterAnsehen-Klasse.
     * Initialisiert die GUI-Komponenten und setzt das Fensterlayout.
     */
    MitarbeiterAnsehen() {
        // Label für die Suche
        JLabel Suche = new JLabel("Suche nach Mitarbeiter-ID");
        Suche.setBounds(15, 13, 150, 20);
        Suche.setSize(160, 30);
        Suche.setFont(new Font("serif", Font.BOLD, 13));
        Suche.setForeground(Color.WHITE);
        add(Suche);

        // Auswahlbox für Mitarbeiter-IDs wird initialisiert und mit Daten aus der
        // Datenbank gefüllt
        MitarbeiterID = new Choice();
        MitarbeiterID.setBounds(180, 20, 150, 20);
        MitarbeiterID.setFont(new Font("Arial", Font.BOLD, 12));
        add(MitarbeiterID);
        try {
            // Connect connection= new Connect();
            Statement statement = Connect.getStatement();
            ResultSet rs = statement.executeQuery("select * from Mitarbeiter");
            while (rs.next()) {
                MitarbeiterID.add(rs.getString("MitarbeiterID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Initialisierung und Konfiguration der Tabelle
        Tabelle = new JTable();
        Tabelle.setSize(300, 40);
        Tabelle.setForeground(Color.BLACK);
        Tabelle.setBackground(Color.GRAY);
        Tabelle.setGridColor(new Color(0, 29, 61));
        Tabelle.setSelectionForeground(Color.WHITE);
        Tabelle.setSelectionBackground(Color.RED);
        Tabelle.setFont(new Font("Arial", Font.BOLD, 10));
        Tabelle.setRowHeight(20);
        Tabelle.setAutoCreateRowSorter(true);

        // Befüllen der Tabelle mit Daten aus der Datenbank
        try {
            Statement statement = Connect.getStatement();
            ResultSet rs = statement.executeQuery("select * from Mitarbeiter");
            Tabelle.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane Panel = new JScrollPane(Tabelle);
        Panel.setBounds(0, 100, 750, 250);
        add(Panel);

        // Initialisierung der Schaltflächen und Konfiguration ihrer Eigenschaften
        ZeigeAlle = new JButton("Zeige alle");
        ZeigeAlle.setBounds(105, 70, 80, 20);
        ZeigeAlle.setSize(110, 25);
        ZeigeAlle.setFont(new Font("Arial", Font.BOLD, 15));
        ZeigeAlle.setForeground(Color.WHITE);
        ZeigeAlle.setBackground(new Color(255, 195, 0));

        ZeigeAlle.addActionListener(this);
        add(ZeigeAlle);

        suchen = new JButton("Suchen");
        suchen.setBounds(5, 70, 80, 20);
        suchen.setSize(90, 25);
        suchen.setFont(new Font("Arial", Font.BOLD, 16));
        suchen.setForeground(Color.WHITE);
        suchen.setBackground(new Color(255, 195, 0));
        suchen.addActionListener(this);
        add(suchen);

        drucken = new JButton("Drucken");
        drucken.setBounds(630, 20, 150, 20);
        drucken.setSize(90, 25);
        drucken.setFont(new Font("Arial", Font.BOLD, 14));
        drucken.setForeground(Color.WHITE);
        drucken.setBackground(new Color(255, 195, 0));
        drucken.addActionListener(this);
        add(drucken);

        bearbeiten = new JButton("Bearbeiten");
        bearbeiten.setBounds(225, 70, 80, 20);
        bearbeiten.setSize(110, 25);
        bearbeiten.setFont(new Font("Arial", Font.BOLD, 14));
        bearbeiten.setForeground(Color.WHITE);
        bearbeiten.setBackground(new Color(255, 195, 0));

        bearbeiten.addActionListener(this);
        add(bearbeiten);

        zuruek = new JButton("Zurück");
        zuruek.setBounds(345, 70, 80, 20);
        zuruek.setSize(90, 25);
        zuruek.setFont(new Font("Arial", Font.BOLD, 16));
        zuruek.setForeground(Color.WHITE);
        zuruek.setBackground(new Color(255, 195, 0));
        zuruek.addActionListener(this);
        add(zuruek);

        setLayout(null);
        setSize(765, 256);
        setLocation(300, 100);
        getContentPane().setBackground(new Color(0, 29, 61));
        setTitle("Mitarbeiter ansehen");
        setVisible(true);

    }

    /**
     * Die actionPerformed-Methode wird aufgerufen, wenn eine Schaltfläche geklickt
     * wird.
     * Entsprechende Aktionen werden dann basierend auf der geklickten Schaltfläche
     * durchgeführt.
     * 
     * @param ae Das ActionEvent-Objekt, das die Aktion repräsentiert.
     */
    public void actionPerformed(ActionEvent ae) {
        // Initialisierung der Schaltflächen und Konfiguration ihrer Eigenschaften
        if (ae.getSource() == suchen) {
            String query = "select * from Mitarbeiter where MitarbeiterID = '" + MitarbeiterID.getSelectedItem() + "'";
            try {
                // Connection connection = Connect.getConnection();
                Statement statement = Connect.getStatement();
                ResultSet rs = statement.executeQuery(query);
                Tabelle.setModel(DbUtils.resultSetToTableModel(rs));

            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == ZeigeAlle) {
            try {
                Statement statement = Connect.getStatement();
                ResultSet rs = statement.executeQuery("select * from Mitarbeiter");
                Tabelle.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == drucken) {
            try {
                Tabelle.print();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == bearbeiten) {
            setVisible(false);
            new MitarbeiterBearbeiten(MitarbeiterID.getSelectedItem());

        } else {
            setVisible(false);
            new Home();
        }
    }

    // Die Hauptmethode, um das Fenster zu starten.
    public static void main(String[] args) {
        new MitarbeiterAnsehen();
    }
}