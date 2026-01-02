import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{
    int age;
    String name;

    public Student(int age, String name){
        this.age = age;
        this.name = name;
    }

    public String toString(){
        return "Student [age=" + age + ", name=" + name + "]";
    }

    public int compareTo(Student that){
        if(this.age > that.age) return 1;
        return -1;
    }
}

public class SortClass {
    public static void main(String[] args) {

        // Comparator<Student> com = new Comparator<Student>() {
        //     public int compare(Student s1, Student s2){
        //         if(s1.age > s2.age) return 1;
        //         return -1;
        //     }
        // };

        //sort version of above code
        Comparator<Student> com = (s1, s2) -> s1.age > s2.age ? 1 : -1;

        
        List<Student> stud = new ArrayList<>();
        stud.add(new Student(20, "Kaushlendra"));
        stud.add(new Student(18, "Ganesh"));
        stud.add(new Student(19, "Abc"));
        stud.add(new Student(12, "Xyz"));

        for(Student s : stud)
            System.out.println(s);

        System.out.println("After Sorting : ");

        // //Method 1, Comperator work
        // Collections.sort(stud, com);
        // for(Student s : stud)
        //     System.out.println(s);

        //Method 2, Comparable work
        Collections.sort(stud);
        for(Student s : stud)
            System.out.println(s);
    }
}
