
package package1;
import base.Person;


public class Student extends Person {
    private double gpa;


    public Student(double gpa, String name, int id) {
        super(name, id);
        this.gpa = gpa;
    }

    public Student(double gpa) {
        this.gpa = gpa;
    }

    public Student() {
    }
    
    public Student(Student s1){
        this(s1.gpa, s1.name, s1.id);
    }
    
    
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public double calc(double g1, double g2){
        gpa = (g1+g2)/2;
        return gpa;
    }
    
    
    @Override
    public String display_info(){
        return "Person{" + "name=" + name + ", id=" + id + ", gpa= "+ gpa +'}';
    }
}
