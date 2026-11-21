import java.util.ArrayList;
import java.util.List;

/**
 * Edge cases for the selection sort and both comparators.
 */
public class SortTestCases {

    public static void main(String[] args) {
        // Test 1: names that differ only in case, and two students with the same name.
        ArrayList<Student> mixed = new ArrayList<>();
        mixed.add(new Student(3, "zoe Adams", "Address C"));
        mixed.add(new Student(9, "Alex Kim", "Address A"));
        mixed.add(new Student(2, "alex Kim", "Address B"));
        mixed.add(new Student(5, "Zoe Adams", "Address D"));
        runBoth("Test 1: case differences and duplicate names", mixed);

        // Test 2: list already in roll-number order (sort must leave it unchanged).
        ArrayList<Student> sorted = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            sorted.add(new Student(i, "Student " + (char) ('F' - i), "Address " + i));
        }
        runBoth("Test 2: already sorted by roll number", sorted);

        // Test 3: list in reverse roll-number order.
        ArrayList<Student> reversed = new ArrayList<>();
        for (int i = 5; i >= 1; i--) {
            reversed.add(new Student(i * 100, "Student " + (char) ('A' + i), "Address " + i));
        }
        runBoth("Test 3: reverse roll-number order", reversed);

        // Test 4: one student and an empty list (sort must not fail).
        ArrayList<Student> one = new ArrayList<>();
        one.add(new Student(42, "Only Student", "Address X"));
        runBoth("Test 4a: single student", one);
        runBoth("Test 4b: empty list", new ArrayList<>());
    }

    static void runBoth(String title, ArrayList<Student> students) {
        System.out.println("\n== " + title + " ==");
        SelectionSort.sort(students, new NameComparator());
        System.out.println("By name:   " + summary(students));
        SelectionSort.sort(students, new RollnoComparator());
        System.out.println("By rollno: " + summary(students));
    }

    static String summary(List<Student> students) {
        if (students.isEmpty()) {
            return "(empty)";
        }
        StringBuilder out = new StringBuilder();
        for (Student s : students) {
            out.append(s.getRollno()).append(' ').append(s.getName()).append(" | ");
        }
        return out.substring(0, out.length() - 3);
    }
}
