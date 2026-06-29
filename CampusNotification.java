import java.util.*;

public class CampusNotification {

    static List<String[]> notifications = new ArrayList<>();
 
    public static void main(String[] args) {
         add("Placement Drive - Infosys", "Placement", "High");
        add("Semester Results Published", "Result",    "Medium");
        add("Hackathon Registration",     "Event",     "Low");
        add("TCS Campus Recruitment",     "Placement", "High");
        add("AI Workshop Tomorrow",       "Event",     "Low");

        System.out.println("\n--- All Notifications ---");
        display(notifications);

        System.out.println("\n--- Mark ID 1 as Read ---");
        markRead(1);
        display(notifications);

        System.out.println("\n--- Search: 'placement' ---");
        search("placement");

        System.out.println("\n--- Sorted by Priority ---");
        sortByPriority();
    }

    static void add(String title, String type, String priority) {
        notifications.add(new String[]{title, type, priority, "Unread"});
    }

    static void markRead(int id) {
        notifications.get(id - 1)[3] = "Read";
    }

    static void search(String keyword) {
        for (String[] n : notifications) {
            if (n[0].toLowerCase().contains(keyword) ||
                n[1].toLowerCase().contains(keyword)) {
                print(notifications.indexOf(n) + 1, n);
            }
        }
    }

    static void sortByPriority() {
        List<String[]> sorted = new ArrayList<>(notifications);
        sorted.sort((a, b) -> rank(b[2]) - rank(a[2]));
        display(sorted);
    }

    static int rank(String p) {
        return p.equals("High") ? 3 : p.equals("Medium") ? 2 : 1;
    }

    static void display(List<String[]> list) {
        for (String[] n : list) {
            print(notifications.indexOf(n) + 1, n);
        }
    }

    static void print(int id, String[] n) {
        System.out.printf("  [%d] %-8s | %-10s | %-35s | %s%n",
            id, n[2], n[1], n[0], n[3]);
    }
}