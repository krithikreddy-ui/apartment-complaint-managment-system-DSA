import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComplaintService {
    private SinglyLinkedList<Complaint> masterList;
    private MyPriorityQueue<Complaint> priorityQueue;
    private CustomQueue<Complaint> fifoQueue;
    private CustomStack<Complaint> resolutionHistory;
    private HashTable<String, List<Complaint>> flatLookup;

    public ComplaintService() {
        masterList = new SinglyLinkedList<>();
        priorityQueue = new MyPriorityQueue<>();
        fifoQueue = new CustomQueue<>();
        resolutionHistory = new CustomStack<>();
        flatLookup = new HashTable<>();
    }

    public void registerComplaint(String flat, String desc, String cat, int urgency) {
        Complaint c = new Complaint(flat, desc, cat, urgency);
        masterList.add(c);
        priorityQueue.enqueue(c);
        fifoQueue.enqueue(c);
        List<Complaint> list = flatLookup.get(flat);
        if (list == null) {
            list = new ArrayList<>();
            flatLookup.put(flat, list);
        }
        list.add(c);
    }

    public Complaint resolveByPriority() {
        if (priorityQueue.isEmpty())
            return null;
        Complaint c = priorityQueue.dequeue();
        markAsResolved(c);
        return c;
    }

    public Complaint resolveByFIFO() {
        if (fifoQueue.isEmpty())
            return null;
        Complaint c = fifoQueue.dequeue();
        markAsResolved(c);
        return c;
    }

    private void markAsResolved(Complaint c) {
        c.setStatus("RESOLVED");
        resolutionHistory.push(c);
    }

    public CustomStack<Complaint> getResolutionHistory() {
        return resolutionHistory;
    }

    public List<Complaint> searchByFlat(String flat) {
        return flatLookup.get(flat);
    }

    public Complaint searchByID(int id) {
        List<Complaint> all = getAllSortedByID();
        int index = SortAlgorithms.binarySearch(all, new Complaint(id));
        if (index != -1)
            return all.get(index);
        return null;
    }

    public List<Complaint> getAllSortedByID() {
        List<Complaint> all = new ArrayList<>();
        for (Complaint c : masterList) {
            all.add(c);
        }
        if (!all.isEmpty()) {
            Collections.sort(all, new Complaint.IDComparator());
        }
        return all;
    }
}
