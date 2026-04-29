/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ankit
 */
public class Student implements Comparable
{
   
    int roll;
    String name;
    float per;

    public Student(int roll, String name, float per) {
        this.roll = roll;
        this.name = name;
        this.per = per;
    }

    @Override
    public String toString() {
        return roll + ":" + name + ":" + per;
    }

    @Override
    public int compareTo(Object o) {
       Student s=(Student)o;
    if(this.roll<s.roll)
    {
        return -1;
    }
    else if(this.roll>s.roll)
    {
        return 1;
    }
    else
    {
        return 0;
    }
    }
    
    
    
    
}
