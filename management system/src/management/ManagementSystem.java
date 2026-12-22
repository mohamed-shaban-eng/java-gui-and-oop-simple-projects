

package management;
import base.Person;
import package1.Student;
import package2.university;


public class ManagementSystem {


    public static void main(String[] args) {
        Person p1 = new Person();
        Person p2 = new Person();
        Person p3 = new Person();
        
        Student s1 = new Student(2.4, "ali", 12345);
        Student s2 = new Student(3.1, "mohamed", 123456);
        new university().compare_student(s1, s2);
        System.out.println(Person.getCount());
        
        
        //test abstract
        // polymorphism
        test t1 = new testclass();
        t1.move();
    }
    
}
