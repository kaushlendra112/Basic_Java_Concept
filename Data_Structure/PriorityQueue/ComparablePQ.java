import java.util.PriorityQueue;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(other.marks, this.marks); // Descending Order
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}

public class ComparablePQ {
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>();

        pq.add(new Student(101, "Alice", 85));
        pq.add(new Student(102, "Bob", 90));
        pq.add(new Student(103, "Charlie", 80));

        while (!pq.isEmpty()) {
            System.out.println(pq.poll()); // Sorted by marks in ascending order
        }
    }
}
