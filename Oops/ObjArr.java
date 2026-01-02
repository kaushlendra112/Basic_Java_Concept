class Student{
    String name;
    int Rollno;
    int marks;
}


public class ObjArr {
    public static void main(String[] args) {
        
        Student students[] = new Student[2];

        students[0] = new Student();
        students[0].name = "Amit";
        students[0].Rollno = 1;
        students[0].marks = 55;

        Student s2 = new Student();
        s2.name = "kau";
        s2.Rollno = 5;
        s2.marks = 35;
        students[1] = s2;

        for(int i=0; i<students.length; i++){
            System.out.println(students[i].Rollno + " " + students[i].marks);
        }
    }
}
