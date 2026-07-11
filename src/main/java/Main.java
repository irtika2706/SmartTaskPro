import database.DatabaseInitializer;
import ui.Dashboard;

public class Main {

    public static void main(String[] args) {

        DatabaseInitializer.initializeDatabase();

        Dashboard dashboard = new Dashboard();
        dashboard.setVisible(true);
    }
}