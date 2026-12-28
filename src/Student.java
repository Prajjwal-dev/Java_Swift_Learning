public class Student {

    //testing pass by value
    public String name;

    public static void change(Student s) {
      //  Student st = new Student();
        s.name = "Ram";
    }

    public static void main(String[] args) {
        Student s = new Student();
        change(s);
//        s.name = "Hari";
        System.out.println(s.name);
    }
}
