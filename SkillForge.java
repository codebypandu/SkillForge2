package DataStructuresProject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Scanner;

public class SkillForge {

    // -------------------- Learner Class --------------------
    static class SkillLearner {
        int learnerId;
        String name;
        String email;
        String currentCourse;
        int skillScore;
        ArrayList<String> completedCourses;
        ArrayList<String> certificates;

        SkillLearner(int id, String n, String e, String c, int s) {
            learnerId = id;
            name = n;
            email = e;
            currentCourse = c;
            skillScore = s;
            completedCourses = new ArrayList<>();
            certificates = new ArrayList<>();
        }

        void display() {
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║              LEARNER DETAILS                 ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.printf("║ %-16s : %-25s ║\n", "Learner ID", learnerId);
            System.out.printf("║ %-16s : %-25s ║\n", "Name", name);
            System.out.printf("║ %-16s : %-25s ║\n", "Email", email);
            System.out.printf("║ %-16s : %-25s ║\n", "Current Course", currentCourse);
            System.out.printf("║ %-16s : %-25s ║\n", "Skill Score", skillScore);
            System.out.println("╚══════════════════════════════════════════════╝");
        }

        void displayCompletedCourses() {
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║            COMPLETED COURSES                 ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            if (completedCourses.isEmpty()) {
                System.out.println("║ No completed courses found.                 ║");
            } else {
                for (int i = 0; i < completedCourses.size(); i++) {
                    System.out.printf("║ %d. %-40s ║\n", i + 1, completedCourses.get(i));
                }
            }
            System.out.println("╚══════════════════════════════════════════════╝");
        }

        void displayCertificates() {
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║              CERTIFICATES                    ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            if (certificates.isEmpty()) {
                System.out.println("║ No certificates earned yet.                 ║");
            } else {
                for (int i = 0; i < certificates.size(); i++) {
                    System.out.printf("║ %d. %-40s ║\n", i + 1, certificates.get(i));
                }
            }
            System.out.println("╚══════════════════════════════════════════════╝");
        }
    }

    // -------------------- Course Class --------------------
    static class Course {
        String courseId;
        String courseName;
        String certificate;

        Course(String id, String name, String cert) {
            courseId = id;
            courseName = name;
            certificate = cert;
        }

        void display() {
            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║               COURSE DETAILS                 ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.printf("║ %-16s : %-25s ║\n", "Course ID", courseId);
            System.out.printf("║ %-16s : %-25s ║\n", "Course Name", courseName);
            System.out.printf("║ %-16s : %-25s ║\n", "Certificate", certificate);
            System.out.println("╚══════════════════════════════════════════════╝");
        }
    }

    // -------------------- Attempt Node --------------------
    static class AttemptNode {
        int attemptNo;
        int score;
        AttemptNode next;

        AttemptNode(int no, int s) {
            attemptNo = no;
            score = s;
            next = null;
        }
    }

    // -------------------- Assessment History --------------------
    static class AssessmentHistory {
        AttemptNode start = null;

        void addAttempt(int no, int score) {
            AttemptNode newnode = new AttemptNode(no, score);
            if (start == null) {
                start = newnode;
            } else {
                AttemptNode ptr = start;
                while (ptr.next != null) {
                    ptr = ptr.next;
                }
                ptr.next = newnode;
            }
        }

        void displayAttempts() {
            if (start == null) {
                System.out.println("No attempts found.");
                return;
            }

            System.out.println("╔══════════════════════════════╗");
            System.out.println("║     ASSESSMENT HISTORY       ║");
            System.out.println("╠══════════════════════════════╣");
            AttemptNode ptr = start;
            while (ptr != null) {
                System.out.printf("║ Attempt %-3d -> Score: %-8d ║\n", ptr.attemptNo, ptr.score);
                ptr = ptr.next;
            }
            System.out.println("╚══════════════════════════════╝");
        }
    }

    // -------------------- Score Stack --------------------
    static class ScoreStack {
        static final int max = 100;
        int top = -1;
        int a[] = new int[max];

        void push(int x) {
            if (top == max - 1) {
                System.out.println("Undo stack is full.");
                return;
            }
            a[++top] = x;
        }

        int pop() {
            if (top == -1) {
                System.out.println("Undo stack is empty.");
                return -1;
            }
            return a[top--];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }

    // -------------------- Support Queue --------------------
    static class TicketNode {
        int ticketId;
        String issue;
        TicketNode next;

        TicketNode(int id, String issue) {
            this.ticketId = id;
            this.issue = issue;
            this.next = null;
        }
    }

    static class SupportQueue {
        TicketNode front = null, rear = null;

        void enqueue(int id, String issue) {
            TicketNode newnode = new TicketNode(id, issue);
            if (front == null && rear == null) {
                front = rear = newnode;
            } else {
                rear.next = newnode;
                rear = newnode;
            }
        }

        void dequeue() {
            if (front == null) {
                System.out.println("No support tickets.");
                return;
            }
            System.out.println("Resolved Ticket -> ID: " + front.ticketId + " | Issue: " + front.issue);
            front = front.next;
            if (front == null) {
                rear = null;
            }
        }

        void display() {
            if (front == null) {
                System.out.println("No support tickets.");
                return;
            }

            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║              SUPPORT TICKETS                 ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            TicketNode ptr = front;
            while (ptr != null) {
                System.out.printf("║ ID: %-5d Issue: %-29s ║\n", ptr.ticketId, ptr.issue);
                ptr = ptr.next;
            }
            System.out.println("╚══════════════════════════════════════════════╝");
        }
    }

    // -------------------- Mentor Circular Queue --------------------
    static class MentorCircularQueue {
        String mentors[] = {"Mentor-A", "Mentor-B", "Mentor-C", "Mentor-D"};
        int i = 0;

        String allocateMentor() {
            String mentor = mentors[i];
            i = (i + 1) % mentors.length;
            return mentor;
        }
    }

    // -------------------- Urgent Ticket --------------------
    static class UrgentTicket {
        int priority;
        String issue;

        UrgentTicket(int p, String i) {
            priority = p;
            issue = i;
        }
    }

    static HashMap<Integer, SkillLearner> learners = new HashMap<>();
    static HashMap<String, Course> courses = new HashMap<>();
    static HashMap<Integer, AssessmentHistory> assessments = new HashMap<>();
    static HashMap<Integer, ScoreStack> undoStacks = new HashMap<>();

    static SupportQueue supportQueue = new SupportQueue();
    static MentorCircularQueue mentorQueue = new MentorCircularQueue();

    static PriorityQueue<UrgentTicket> urgentTickets =
            new PriorityQueue<>((a, b) -> b.priority - a.priority);

    static Scanner sc = new Scanner(System.in);

    static void line() {
        System.out.println("════════════════════════════════════════════════════════════");
    }

    static void title(String text) {
        line();
        System.out.println("        " + text);
        line();
    }

    static void success(String msg) {
        System.out.println("✅ " + msg);
    }

    static void error(String msg) {
        System.out.println("❌ " + msg);
    }

    static int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            } else {
                error("Invalid input. Please enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // -------------------- Initial Data --------------------
    static void loadLearners() {
        learners.put(101, new SkillLearner(101, "Prince", "prince@gmail.com", "Java", 85));
        learners.put(102, new SkillLearner(102, "Rahul", "rahul@gmail.com", "Python", 78));
        learners.put(103, new SkillLearner(103, "Anjali", "anjali@gmail.com", "DSA", 90));
        learners.put(104, new SkillLearner(104, "Kiran", "kiran@gmail.com", "WebDev", 75));
        learners.put(105, new SkillLearner(105, "Sneha", "sneha@gmail.com", "AI", 88));
        learners.put(106, new SkillLearner(106, "Arjun", "arjun@gmail.com", "Java", 80));
        learners.put(107, new SkillLearner(107, "Ravi", "ravi@gmail.com", "Python", 72));
        learners.put(108, new SkillLearner(108, "Meena", "meena@gmail.com", "DSA", 95));
        learners.put(109, new SkillLearner(109, "Vikram", "vikram@gmail.com", "WebDev", 76));
        learners.put(110, new SkillLearner(110, "Pooja", "pooja@gmail.com", "AI", 89));

        for (int id : learners.keySet()) {
            assessments.put(id, new AssessmentHistory());
            undoStacks.put(id, new ScoreStack());
        }

        learners.get(101).completedCourses.add("C Programming");
        learners.get(101).completedCourses.add("Java Basics");
        learners.get(101).certificates.add("C Programming Certificate");
        learners.get(101).certificates.add("Java Basics Certificate");

        learners.get(103).completedCourses.add("Data Structures");
        learners.get(103).certificates.add("DSA Certificate");

        learners.get(105).completedCourses.add("Introduction to AI");
        learners.get(105).certificates.add("AI Foundation Certificate");
    }

    static void loadCourses() {
        courses.put("C101", new Course("C101", "Java Programming", "Java Certificate"));
        courses.put("C102", new Course("C102", "Python Programming", "Python Certificate"));
        courses.put("C103", new Course("C103", "Data Structures", "DSA Certificate"));
        courses.put("C104", new Course("C104", "Web Development", "Web Dev Certificate"));
        courses.put("C105", new Course("C105", "Artificial Intelligence", "AI Certificate"));
    }

    // -------------------- Learner Methods --------------------
    static void displayAllLearners() {
        title("ALL LEARNERS");
        if (learners.isEmpty()) {
            error("No learners found.");
            return;
        }
        for (SkillLearner l : learners.values()) {
            l.display();
        }
    }

    static void addLearner() {
        title("ADD LEARNER");
        int id = readInt("Enter Learner ID: ");

        if (learners.containsKey(id)) {
            error("Learner ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Current Course: ");
        String course = sc.nextLine();

        int score = readInt("Enter Skill Score: ");

        learners.put(id, new SkillLearner(id, name, email, course, score));
        assessments.put(id, new AssessmentHistory());
        undoStacks.put(id, new ScoreStack());

        success("Learner added successfully.");
    }

    static void viewParticularLearner() {
        title("VIEW PARTICULAR LEARNER");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        learners.get(id).display();
    }

    // -------------------- Course Methods --------------------
    static void displayAllCourses() {
        title("ALL COURSES");
        if (courses.isEmpty()) {
            error("No courses found.");
            return;
        }
        for (Course c : courses.values()) {
            c.display();
        }
    }

    static void addCourse() {
        title("ADD COURSE");

        System.out.print("Enter Course ID: ");
        String id = sc.nextLine();

        if (courses.containsKey(id)) {
            error("Course ID already exists.");
            return;
        }

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Certificate Name: ");
        String cert = sc.nextLine();

        courses.put(id, new Course(id, name, cert));
        success("Course added successfully.");
    }

    // -------------------- Completed Courses and Certificates --------------------
    static void markCourseCompleted() {
        title("MARK COURSE AS COMPLETED");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        System.out.print("Enter Completed Course Name: ");
        String completedCourse = sc.nextLine();

        System.out.print("Enter Certificate Name: ");
        String certificate = sc.nextLine();

        SkillLearner learner = learners.get(id);
        learner.completedCourses.add(completedCourse);
        learner.certificates.add(certificate);

        success("Completed course and certificate added for learner " + learner.name);
    }

    static void viewCompletedCourses() {
        title("VIEW COMPLETED COURSES");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        System.out.println("Learner Name: " + learners.get(id).name);
        learners.get(id).displayCompletedCourses();
    }

    static void viewCertificates() {
        title("VIEW CERTIFICATES");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        System.out.println("Learner Name: " + learners.get(id).name);
        learners.get(id).displayCertificates();
    }

    // -------------------- Assessment Methods --------------------
    static void addAssessmentAttempt() {
        title("ADD ASSESSMENT ATTEMPT");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        int no = readInt("Enter Attempt Number: ");
        int score = readInt("Enter Score: ");

        assessments.get(id).addAttempt(no, score);
        undoStacks.get(id).push(learners.get(id).skillScore);
        learners.get(id).skillScore = score;

        success("Assessment attempt added.");
    }

    static void displayAssessmentAttempts() {
        title("VIEW ASSESSMENT ATTEMPTS");
        int id = readInt("Enter Learner ID: ");

        if (!assessments.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        assessments.get(id).displayAttempts();
    }

    static void undoSkillScore() {
        title("UNDO SKILL SCORE");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        ScoreStack stack = undoStacks.get(id);
        if (stack.isEmpty()) {
            error("No previous score to undo.");
            return;
        }

        int previousScore = stack.pop();
        learners.get(id).skillScore = previousScore;
        success("Undo successful. Restored Skill Score = " + previousScore);
    }

    // -------------------- Support Ticket Methods --------------------
    static void raiseSupportTicket() {
        title("RAISE SUPPORT TICKET");
        int id = readInt("Enter Ticket ID: ");

        System.out.print("Enter Issue: ");
        String issue = sc.nextLine();

        supportQueue.enqueue(id, issue);
        success("Support ticket raised.");
    }

    static void resolveSupportTicket() {
        title("RESOLVE SUPPORT TICKET");
        supportQueue.dequeue();
    }

    static void displaySupportTickets() {
        title("VIEW SUPPORT TICKETS");
        supportQueue.display();
    }

    // -------------------- Urgent Ticket Methods --------------------
    static void addUrgentTicket() {
        title("ADD URGENT TICKET");
        int p = readInt("Enter Priority (Higher number = More urgent): ");

        System.out.print("Enter Urgent Issue: ");
        String issue = sc.nextLine();

        urgentTickets.add(new UrgentTicket(p, issue));
        success("Urgent ticket added.");
    }

    static void resolveUrgentTicket() {
        title("RESOLVE URGENT TICKET");
        if (urgentTickets.isEmpty()) {
            error("No urgent tickets.");
            return;
        }

        UrgentTicket t = urgentTickets.poll();
        success("Resolved Urgent Ticket -> Priority: " + t.priority + " | Issue: " + t.issue);
    }

    // -------------------- Mentor Allocation --------------------
    static void assignMentor() {
        title("ASSIGN MENTOR");
        int id = readInt("Enter Learner ID: ");

        if (!learners.containsKey(id)) {
            error("Learner not found.");
            return;
        }

        String mentor = mentorQueue.allocateMentor();
        success("Learner " + learners.get(id).name + " is assigned to " + mentor);
    }

    // -------------------- Binary Search --------------------
    static void binarySearchLearner() {
        title("SEARCH LEARNER BY ID");
        if (learners.isEmpty()) {
            error("No learners available.");
            return;
        }

        int ids[] = new int[learners.size()];
        int i = 0;
        for (int id : learners.keySet()) {
            ids[i++] = id;
        }

        Arrays.sort(ids);

        int key = readInt("Enter Learner ID to search: ");

        int low = 0, high = ids.length - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;
            if (key > ids[mid]) {
                low = mid + 1;
            } else if (key < ids[mid]) {
                high = mid - 1;
            } else {
                found = true;
                break;
            }
        }

        if (found) {
            success("Learner Found");
            learners.get(key).display();
        } else {
            error("Learner Not Found.");
        }
    }

    // -------------------- Quick Sort --------------------
    static void quickSort(SkillLearner a[], int first, int last) {
        int i, j;
        SkillLearner pivot, temp;

        if (first < last) {
            pivot = a[first];
            i = first;
            j = last;

            while (i < j) {
                while (i < last && a[i].skillScore <= pivot.skillScore) {
                    i++;
                }
                while (a[j].skillScore > pivot.skillScore) {
                    j--;
                }
                if (i < j) {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }

            temp = a[first];
            a[first] = a[j];
            a[j] = temp;

            quickSort(a, first, j - 1);
            quickSort(a, j + 1, last);
        }
    }

    static void sortLearnersBySkillScore() {
        title("SORT LEARNERS BY SKILL SCORE");
        if (learners.isEmpty()) {
            error("No learners available.");
            return;
        }

        SkillLearner arr[] = learners.values().toArray(new SkillLearner[0]);
        quickSort(arr, 0, arr.length - 1);

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║     SORTED LEARNERS BY SCORE (DESC)          ║");
        System.out.println("╠══════════════════════════════════════════════╣");

        for (int i = arr.length - 1; i >= 0; i--) {
            SkillLearner l = arr[i];
            System.out.printf("║ %-3d | %-15s | Score: %-18d ║\n",
                    l.learnerId, l.name, l.skillScore);
        }

        System.out.println("╚══════════════════════════════════════════════╝");
    }

    // -------------------- Top Learners --------------------
    static void showTopLearners() {
        title("TOP PERFORMING LEARNERS");

        PriorityQueue<SkillLearner> pq = new PriorityQueue<>((a, b) -> b.skillScore - a.skillScore);
        for (SkillLearner l : learners.values()) {
            pq.add(l);
        }

        int count = 1;
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║                TOP 5 LEARNERS                ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        while (!pq.isEmpty() && count <= 5) {
            SkillLearner l = pq.poll();
            System.out.printf("║ Rank %-2d -> %-3d | %-10s | %-16d ║\n",
                    count, l.learnerId, l.name, l.skillScore);
            count++;
        }
        System.out.println("╚══════════════════════════════════════════════╝");
    }

    // -------------------- Menu --------------------
    static void menu() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║               SKILLFORGE MAIN MENU                 ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("║ 1.  Display All Learners                           ║");
        System.out.println("║ 2.  Add Learner                                    ║");
        System.out.println("║ 3.  View Particular Learner                        ║");
        System.out.println("║ 4.  Display All Courses                            ║");
        System.out.println("║ 5.  Add Course                                     ║");
        System.out.println("║ 6.  Mark Course as Completed                       ║");
        System.out.println("║ 7.  View Completed Courses of Learner              ║");
        System.out.println("║ 8.  View Certificates of Learner                   ║");
        System.out.println("║ 9.  Add Assessment Attempt                         ║");
        System.out.println("║ 10. View Assessment Attempts                       ║");
        System.out.println("║ 11. Undo Skill Score Update                        ║");
        System.out.println("║ 12. Raise Support Ticket                           ║");
        System.out.println("║ 13. Resolve Support Ticket                         ║");
        System.out.println("║ 14. View Support Tickets                           ║");
        System.out.println("║ 15. Assign Mentor                                  ║");
        System.out.println("║ 16. Search Learner by ID                           ║");
        System.out.println("║ 17. Sort Learners by Skill Score                   ║");
        System.out.println("║ 18. Show Top Learners                              ║");
        System.out.println("║ 19. Add Urgent Ticket                              ║");
        System.out.println("║ 20. Resolve Urgent Ticket                          ║");
        System.out.println("║ 21. Exit                                           ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
    }

    // -------------------- Main --------------------
    public static void main(String[] args) {
        loadLearners();
        loadCourses();

        while (true) {
            menu();
            int ch = readInt("Enter your choice: ");

            switch (ch) {
                case 1:
                    displayAllLearners();
                    break;
                case 2:
                    addLearner();
                    break;
                case 3:
                    viewParticularLearner();
                    break;
                case 4:
                    displayAllCourses();
                    break;
                case 5:
                    addCourse();
                    break;
                case 6:
                    markCourseCompleted();
                    break;
                case 7:
                    viewCompletedCourses();
                    break;
                case 8:
                    viewCertificates();
                    break;
                case 9:
                    addAssessmentAttempt();
                    break;
                case 10:
                    displayAssessmentAttempts();
                    break;
                case 11:
                    undoSkillScore();
                    break;
                case 12:
                    raiseSupportTicket();
                    break;
                case 13:
                    resolveSupportTicket();
                    break;
                case 14:
                    displaySupportTickets();
                    break;
                case 15:
                    assignMentor();
                    break;
                case 16:
                    binarySearchLearner();
                    break;
                case 17:
                    sortLearnersBySkillScore();
                    break;
                case 18:
                    showTopLearners();
                    break;
                case 19:
                    addUrgentTicket();
                    break;
                case 20:
                    resolveUrgentTicket();
                    break;
                case 21:
                    title("THANK YOU FOR USING SKILLFORGE");
                    System.exit(0);
                    break;
                default:
                    error("Invalid choice.");
            }
        }
    }
}
