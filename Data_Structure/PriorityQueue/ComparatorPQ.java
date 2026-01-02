import java.util.PriorityQueue;
import java.util.Comparator;

class Student {
    int id;
    String name;
    int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}

// Custom Comparator for sorting by marks (ascending order)
class StudentComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.marks, s2.marks);
    }
}

public class ComparatorPQ {
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>(new StudentComparator());

        pq.add(new Student(101, "Alice", 85));
        pq.add(new Student(102, "Bob", 90));
        pq.add(new Student(103, "Charlie", 80));

        while (!pq.isEmpty()) {
            System.out.println(pq.poll()); // Sorted by marks in ascending order
        }
    }
}