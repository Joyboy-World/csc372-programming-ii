import java.util.Comparator;

/**
 * Orders students alphabetically by name, ignoring case.
 * Students with the same name fall back to roll number so the order is always defined.
 */
public class NameComparator implements Comparator<Student> {

    @Override
    public int compare(Student a, Student b) {
        int byName = a.getName().compareToIgnoreCase(b.getName());
        return byName != 0 ? byName : Integer.compare(a.getRollno(), b.getRollno());
    }
}
