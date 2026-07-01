/**
 *Mitarbeiter-Management-System
 * @author Hasan
 * @version 15.01.2024
 */

 // relevante Imports 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


 /**
     * Konstruktor für die MitarbeiterLoeschen-Klasse.
     * Initialisiert die GUI-Komponenten und setzt das Fensterlayout.
     */
public class MitarbeiterLoeschen extends JFrame implements ActionListener {

    Choice MitarbeiterID;
    JButton loeschen, zuruek;

    MitarbeiterLoeschen() {

        JLabel heading = new JLabel("Mitarbeiter Informationen löschen");
        heading.setBounds(40, 0, 500, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(Color.WHITE);
        add(heading);
        

        JLabel labelMitarbeiterID = new JLabel("Mitarbeiter-ID");
        labelMitarbeiterID.setBounds(50, 50, 100, 30);
        labelMitarbeiterID.setFont(new Font("Serif", Font.BOLD, 15));
        labelMitarbeiterID.setForeground(Color.WHITE);
        add(labelMitarbeiterID);

        MitarbeiterID = new Choice();
        MitarbeiterID.setBounds(200, 55, 150, 30);
        MitarbeiterID.setFont(new Font("Arial", Font.BOLD, 15));
       
        add(MitarbeiterID);

        try {
            Statement statement = Connect.getStatement();
            ResultSet resultSet = statement.executeQuery("select * from Mitarbeiter");
            while(resultSet.next()) {
                MitarbeiterID.add(resultSet.getString("MitarbeiterID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        // Weitere Initialisierung der GUI-Komponenten
        JLabel labelName = new JLabel("Name");
        labelName.setBounds(50, 100, 100, 30);
        labelName.setFont(new Font("Serif", Font.BOLD, 15));
        labelName.setForeground(Color.WHITE);
        add(labelName);

        JLabel Name = new JLabel();
        Name.setBounds(200, 100, 100, 30);
        Name.setFont(new Font("Arial", Font.BOLD, 15));
        Name.setForeground(Color.WHITE);
        add(Name);

        JLabel labelTelefon = new JLabel("Telefon");
        labelTelefon.setBounds(50, 150, 100, 30);
        labelTelefon.setFont(new Font("serif", Font.BOLD, 15));
        labelTelefon.setForeground(Color.WHITE);
        add(labelTelefon);

        JLabel Telefon = new JLabel();
        Telefon.setBounds(200, 150, 100, 30);
        Telefon.setFont(new Font("Arial", Font.BOLD, 15));
        Telefon.setForeground(Color.WHITE);
        add(Telefon);

        JLabel labelEmail = new JLabel("E-Mail");
        labelEmail.setBounds(50, 200, 100, 30);
        labelEmail.setFont(new Font("Serif", Font.BOLD, 15));
        labelEmail .setForeground(Color.WHITE);
        add(labelEmail);

        JLabel Email = new JLabel();
        Email.setBounds(200, 200, 200, 30);
        Email.setFont(new Font("Arial", Font.BOLD, 15));
        Email.setForeground(Color.WHITE);
        add(Email);

    
        try {
          //  Connection connection = Connect.getConnection();
            Statement statement = Connect.getStatement();
            ResultSet resultSet = statement.executeQuery("select * from Mitarbeiter where MitarbeiterID = '"+MitarbeiterID.getSelectedItem()+"' ");//query
            while(resultSet.next()) {
                Name.setText(resultSet.getString("Name"));
                Telefon.setText(resultSet.getString("Telefon"));
                Email.setText(resultSet.getString("Email"));
                }
      } catch (Exception e) {
                e.printStackTrace();
            }
            
         MitarbeiterID.addItemListener(new ItemListener() {
             public void itemStateChanged(ItemEvent ie) {
                    try {
                        Statement statement = Connect.getStatement();
                        String query = "select * from Mitarbeiter where MitarbeiterID = '"+MitarbeiterID.getSelectedItem()+"'";
                        ResultSet resultSet = statement.executeQuery(query);
                        while(resultSet.next()) {
                            Name.setText(resultSet.getString("Name"));
                            Telefon.setText(resultSet.getString("Telefon"));
                            Email.setText(resultSet.getString("Email"));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
        });

        loeschen = new JButton("Löschen");
        loeschen.setBounds(80, 275, 100, 30);
        loeschen.setFont(new Font("Overpass", Font.BOLD, 16));
        loeschen.setBackground(new Color(255, 195, 0));
        loeschen.setForeground(Color.WHITE);
        loeschen.addActionListener(this);
        add(loeschen);

        zuruek = new JButton("Zurück");
        zuruek.setBounds(220, 275, 100, 30);
        zuruek.setFont(new Font("Overpass", Font.BOLD, 16));
        zuruek.setBackground(new Color(255, 195, 0));
        zuruek.setForeground(Color.WHITE);
        zuruek.addActionListener(this);
        add(zuruek);

        setLayout(null);
        setSize(500, 400);
        setLocation(300, 100);
        getContentPane().setBackground(new Color(0, 29, 61));
        setTitle("Mitarbeiter entfernen");
        setVisible(true);
    }

    /**
     * Die actionPerformed-Methode wird aufgerufen, wenn eine Schaltfläche geklickt wird.
     * Entsprechende Aktionen werden basierend auf der geklickten Schaltfläche durchgeführt.
     * @param ae Das ActionEvent-Objekt, das die Aktion repräsentiert.
     */
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == loeschen) {
            try {
                Statement statement = Connect.getStatement();
                String query = "delete from Mitarbeiter where MitarbeiterID = '"+MitarbeiterID.getSelectedItem()+"'";
                statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Mitarbeiter Informationen erfolgreich gelöscht");
                setVisible(false);
                new Home();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    //Die Hauptmethode, um das Fenster zu starten.
    public static void main(String[] args) {
        new MitarbeiterLoeschen();
    }
}
