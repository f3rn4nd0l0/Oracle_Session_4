/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electricidad.aflda.oracle4student;

/**
 *
 * @author ferlo
 */
public class Student {
    
    String fName;
    String lName;
    int stuId;
    String stuStatus;

    public Student(String fName, String lName, int stuId, String stuStatus) {
        this.fName = fName;
        this.lName = lName;
        this.stuId = stuId;
        this.stuStatus = stuStatus;
    }
    
    public void info(){
        System.out.println("First name: " + fName + ", last name: " + lName + " ID: " + stuId + ", Status: " + stuStatus);
    }
    
}
