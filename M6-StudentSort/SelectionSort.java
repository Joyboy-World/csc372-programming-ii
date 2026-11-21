import java.util.Comparator;
import java.util.List;

/**
 * Selection sort written by hand (no library sort). The comparator decides the order,
 * so the same method sorts by name or by roll number.
 */
public final class SelectionSort {

    private SelectionSort() {
    }

    public static <T> void sort(List<T> list, Comparator<? super T> comparator) {
        for (int start = 0; start < list.size() - 1; start++) {
            // Find the smallest remaining element.
            int smallest = start;
            for (int i = start + 1; i < list.size(); i++) {
                if (comparator.compare(list.get(i), list.get(smallest)) < 0) {
                    smallest = i;
                }
            }
            // Swap it into place at the front of the unsorted part.
            if (smallest != start) {
                T temp = list.get(start);
                list.set(start, list.get(smallest));
                list.set(smallest, temp);
            }
        }
    }
}
