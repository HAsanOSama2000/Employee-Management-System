/**
 * Mitarbeiter-Management-System
 * @author Hasan
 * @version 15.01.2024
 */

// relevante Imports ;
import java.sql.*;

/**
 * Die Klasse Connect stellt eine Verbindung zur SQL Server-Datenbank her.
 * Sie verwendet JDBC, um eine Verbindung zu einer Datenbank mit dem Namen
 * Mitarbeitermanagementsystem herzustellen.
 */
public class Connect {

    /**
     * Das Connection-Objekt für die Datenbankverbindung.
     */
    private static Connection connection;

    /**
     * Das Statement-Objekt für die Ausführung von SQL-Anweisungen.
     */
    private static Statement statement;
    /**
     * Statischer Initialisierungsblock, der beim Laden der Klasse ausgeführt wird.
     */
    static {
        try {

            // Verbindungsinformationen zur Datenbank
            String connectionString = "jdbc:sqlserver://YOUR_SERVER:1433;databaseName=YOUR_DATABASENAME;user=YOUR_USERNAME;password=YOUR_PASSWORD;TrustServerCertificate=True;";
            // Verbindung zur Datenbank herstellen
            connection = DriverManager.getConnection(connectionString);
            // Erstellen eines Statements
            statement = connection.createStatement();

        } catch (SQLException e) {
            // Bei Fehlern während der Verbindungsaufnahme die Fehlerinformationen ausgeben

        }
    }

    /**
     * Gibt das Connection-Objekt zurück, das die Verbindung zur Datenbank
     * repräsentiert.
     * 
     * @return Eine Connection-Instanz, die die Verbindung zur Datenbank
     *         repräsentiert.
     */
    public static Connection getConnection() {
        return connection;
    }

    /**
     * Gibt das Statement-Objekt zurück, das für die Ausführung von SQL-Anweisungen
     * verwendet wird.
     * 
     * @return Ein Statement-Instanz, die für die Ausführung von SQL-Anweisungen
     *         verwendet wird.
     */
    public static Statement getStatement() {
        return statement;
    }

    // Die Hauptmethode, um die Datenbankverbindung zu testen.
    public static void main(String[] args) {
        // Verbindungsstring für die Datenbankverbindung
        // String
        // connectionString="jdbc:sqlserver://KUC0292;Database:MitarbeitermanagCementsystem;
        // IntegratedSecurity=true";
        // String
        // connectionString="jdbc:sqlserver://KUC0292.Mitarbeitermanagementsystem:1433;"+"user=SA;"+"database=Mitarbeitermanagementsystem;"+"password=Seiten2000Starke25SA;"+"encrypt=true;"+"trustServerCertificate=false;"+"loginTimeout=20;";
        String connectionString = "jdbc:sqlserver://KUC0292:1433;databaseName=Mitarbeitermanagementsystem;user=SA;password=Seiten2000Starke25SA; TrustServerCertificate=True; ";
        // String
        // connectionString="jdbc:sqlserver://KUC0292:1433;"+"user=SA;"+"database=Mitarbeitermanagementsystem;"+"password=Seiten2000Starke25SA;"+"trustServerCertificate=false;"+"loginTimeout=20;";

        try {
            // Verbindung zur Datenbank herstellen
            connection = DriverManager.getConnection(connectionString);
            // Ausgabe zur Bestätigung der erfolgreichen Verbindung
            System.out.println("Verbunden");
            // Statement-Objekt für die Datenbankverbindung initialisieren
            statement = connection.createStatement();
        } catch (SQLException e) {
            // Bei Fehlern während der Verbindungsaufnahme die Fehlerinformationen ausgeben
            System.out.println("Keine Verbindung zur Datenbank möglich: " + e);
            e.printStackTrace();
        }

    }

}
