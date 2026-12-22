

package base;


public class Person {
    protected String name;
    protected int id;
    private static int count = 0;
    
    static{
        System.out.println("System Intialized...");
    }
    public Person(String name, int id) {
        this.name = name;
        this.id = id;
        count++;
    }

    public Person() {
        count++;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public static int getCount() {
        return count;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static void setCount(int count) {
        Person.count = count;
    }
    
    
    
    

    public String display_info() {
        return "Person{" + "name=" + name + ", id=" + id + '}';
    }
    
}
