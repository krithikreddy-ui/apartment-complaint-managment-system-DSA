
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class MainApart {

    private static ComplaintService service = new ComplaintService();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> runApp());
    }

    private static void runApp() {
        String menu = "Apartment Complaint System\n" +
                "1. Register Complaint\n" +
                "2. Search by Flat Number\n" +
                "3. Search by ID\n" +
                "4. Resolve by Priority\n" +
                "5. Resolve by Arrival (FIFO)\n" +
                "6. View All Complaints (Sorted)\n" +
                "7. View Resolution History\n" +
                "8. Exit";

        while (true) {
            String input = JOptionPane.showInputDialog(null, menu, "Complaint System", JOptionPane.PLAIN_MESSAGE);
            if (input == null) // user closed dialog
                break;
            try {
                int choice = Integer.parseInt(input.trim());
                switch (choice) {
                    case 1:
                        register();
                        break;
                    case 2:
                        searchByFlat();
                        break;
                    case 3:
                        searchByID();
                        break;
                    case 4:
                        resolve(true);
                        break;
                    case 5:
                        resolve(false);
                        break;
                    case 6:
                        viewAll();
                        break;
                    case 7:
                        viewHistory();
                        break;
                    case 8:
                        JOptionPane.showMessageDialog(null, "Exiting System. Goodbye!");
                        return;
                    default:
                        JOptionPane.showMessageDialog(null, "Invalid Choice!");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    private static void register() {
        String flat = JOptionPane.showInputDialog("Flat Number:");
        if (flat == null) return;
        String cat = JOptionPane.showInputDialog("Category (Plumbing/Electrical/Sanitation/Lift/Security):");
        if (cat == null) return;
        String desc = JOptionPane.showInputDialog("Description:");
        if (desc == null) return;
        String urgStr = JOptionPane.showInputDialog("Urgency (1:High, 2:Medium, 3:Low):");
        if (urgStr == null) return;
        try {
            int urg = Integer.parseInt(urgStr);
            service.registerComplaint(flat, desc, cat, urg);
            JOptionPane.showMessageDialog(null, "Complaint Registered Successfully!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid urgency value.");
        }
    }

    private static void searchByFlat() {
        String flat = JOptionPane.showInputDialog("Enter Flat Number:");
        if (flat == null) return;
        List<Complaint> results = service.searchByFlat(flat);
        displayList(results, "No complaints found for this flat.");
    }

    private static void searchByID() {
        String idStr = JOptionPane.showInputDialog("Enter Complaint ID:");
        if (idStr == null) return;
        try {
            int id = Integer.parseInt(idStr);
            Complaint c = service.searchByID(id);
            if (c != null)
                JOptionPane.showMessageDialog(null, "Found:\n" + c);
            else
                JOptionPane.showMessageDialog(null, "Complaint ID not found.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid ID format.");
        }
    }

    private static void resolve(boolean usePriority) {
        Complaint c = usePriority ? service.resolveByPriority() : service.resolveByFIFO();
        if (c == null) {
            JOptionPane.showMessageDialog(null, "No pending complaints.");
        } else {
            JOptionPane.showMessageDialog(null, "Resolved (" + (usePriority ? "Priority" : "FIFO") + "):\n" + c + "\nStatus updated to RESOLVED and added to history.");
        }
    }

    private static void viewAll() {
        List<Complaint> all = service.getAllSortedByID();
        displayList(all, "No complaints registered yet.");
    }

    private static void viewHistory() {
        CustomStack<Complaint> history = service.getResolutionHistory();
        if (history.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No resolved complaints in history.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("--- RESOLUTION HISTORY (LAST RESOLVED FIRST) ---\n");
            List<Complaint> list = history.toList();
            for (Complaint c : list) {
                sb.append(c).append("\n\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private static void displayList(List<Complaint> list, String emptyMsg) {
        if (list == null || list.isEmpty()) {
            JOptionPane.showMessageDialog(null, emptyMsg);
        } else {
            StringBuilder sb = new StringBuilder();
            for (Complaint c : list)
                sb.append(c).append("\n\n");
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }
}