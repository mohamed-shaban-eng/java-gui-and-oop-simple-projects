

package management;



public class testclass implements test, test2 {    // if it was abstract class you can not implement abstract methods in interface 

    @Override
    public void move() {
        System.out.println("from class");
    }

    @Override
    public void walk() {
    }
    
}
