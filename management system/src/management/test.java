/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package management;

/**
 *
 * @author DELL
 */
public interface test {
    public int x =0;    // its default for data  public, static(relayed to parent not obj), final couldn't to change
    public void move();  // its not allowed to make methid static or final because you will override them
// its default fot methods public, abstract(not have body should be implemented in class)
    
    public default void walk(){
        System.out.println("function have default body , you not obligation to implement it untill you want to change its body");
    }
}
