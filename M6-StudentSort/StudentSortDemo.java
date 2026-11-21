import java.util.ArrayList;
import java.util.List;

/**
 * Stores 10 students in an ArrayList and sorts them by name and by roll number.
 */
public class StudentSortDemo {

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1042, "Maria Lopez", "14 Oak St, Denver, CO"));
        students.add(new Student(1007, "James Carter", "220 Pine Ave, Austin, TX"));
        students.add(new Student(1093, "Aisha Khan", "8 Lake Rd, Seattle, WA"));
        students.add(new Student(1015, "Devon Brooks", "301 Elm St, Atlanta, GA"));
        students.add(new Student(1068, "Chen Wei", "77 Bay Blvd, Oakland, CA"));
        students.add(new Student(1001, "Olivia Grant", "5 Hill Ct, Boston, MA"));
        students.add(new Student(1084, "Ben Ortiz", "940 Mesa Dr, Phoenix, AZ"));
        students.add(new Student(1029, "Sofia Rossi", "12 Main St, Chicago, IL"));
        students.add(new Student(1056, "Liam Murphy", "63 River Ln, Portland, OR"));
        students.add(new Student(1031, "Nina Patel", "410 Park Pl, Newark, NJ"));

        print("Original order", students);

        SelectionSort.sort(students, new NameComparator());
        print("Sorted by name", students);

        SelectionSort.sort(students, new RollnoComparator());
        print("Sorted by roll number", students);
    }

    static void print(String title, List<Student> students) {
        System.out.println("\n" + title + " (" + students.size() + " students)");
        System.out.println("Roll  Name               Address");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
