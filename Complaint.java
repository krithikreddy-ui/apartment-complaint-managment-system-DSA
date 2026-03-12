import java.util.Comparator;

public class Complaint implements Comparable<Complaint> {
    private static int idCounter = 1000;

    private int complaintID;
    private String flatNumber;
    private String description;
    private String category;
    private int urgency;
    private String status;

    public Complaint(String flatNumber, String description, String category, int urgency) {
        this.complaintID = idCounter++;
        this.flatNumber = flatNumber;
        this.description = description;
        this.category = category;
        this.urgency = urgency;
        this.status = "OPEN";
    }

    // dummy constructor for searching
    public Complaint(int id) {
        this.complaintID = id;
    }

    public int getComplaintID() { return complaintID; }
    public String getFlatNumber() { return flatNumber; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getUrgency() { return urgency; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public int compareTo(Complaint other) {
        return Integer.compare(this.urgency, other.urgency);
    }

    public static class IDComparator implements Comparator<Complaint> {
        @Override
        public int compare(Complaint c1, Complaint c2) {
            return Integer.compare(c1.getComplaintID(), c2.getComplaintID());
        }
    }

    @Override
    public String toString() {
        return "[" + complaintID + "] Flat: " + flatNumber +
                " | Cat: " + category +
                " | Urgency: " + urgency +
                " | Status: " + status +
                "\nDesc: " + description;
    }
}
