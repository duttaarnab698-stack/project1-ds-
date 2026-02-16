class Student {
    String name;
    String age;
    public void studentInfor()
    {
        System.out.println(this.name);
        System.out.println(this.age);
    }
}
public class oops2 {
   public static void main(String[] args) {
        Student s1 = new Student();
    s1.name="Arnab";
    s1.age="20";

    s1.studentInfor();
   }
    
}
