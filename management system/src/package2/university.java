

package package2;
import package1.Student;


public class university {
    
    public static class Details{
        public Details(){
            System.out.println("...");
        }
    }
    
    public void compare_student(Student s1, Student s2){
        if(s1.getGpa() > s2.getGpa()){
            System.out.println("Student one is excellent");
        }
        else if( s2.getGpa() > s1.getGpa()){
            System.out.println("Student two is excellent");
        }
        else{
            System.out.println("equal degree");    
            }
    }

}
