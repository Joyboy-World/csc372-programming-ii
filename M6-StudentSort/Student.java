/**
 * A student record: roll number, name, and address.
 */
public class Student {

    private final int rollno;
    private final String name;
    private final String address;

    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return String.format("%4d  %-18s %s", rollno, name, address);
    }
}
