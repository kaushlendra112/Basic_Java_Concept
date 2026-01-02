class Student{
    private int age;
    private String name;

    public void setAge(int age){
        this.age = age;
    }
    public void setName(String name){
        this.name = name;
    }

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }
}
public class GetterSetter {
    
    public static void main(String[] args) {
        
        Student obj = new Student();
        obj.setAge(18);
        obj.setName("Kaush");

        System.out.println("Name : " + obj.getName() + ", " + "Age - " + obj.getAge());
    }
}
