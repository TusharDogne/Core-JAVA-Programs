
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ankit
 */
public class Test {
  
    public static void main(String[] args) {
       Student s1=new Student(102,"Ramlal",12.3f);
       Student s2=new Student(101,"Shamlal",23.45f);
       Student s3=new Student(103,"Babulal",15.5f);
    
    ArrayList<Student> al=new ArrayList<>();
    
    al.add(s1);
    al.add(s2);
    al.add(s3);
    
        //System.out.println(al);
    
        
        Iterator<Student> itr=al.iterator();
        
        while(itr.hasNext())
        {
            Student s=itr.next();
            System.out.println(s);
        }
    
        Collections.sort(al);
        System.out.println("After sort roll no-");
         Iterator<Student> itr2=al.iterator();
        
        while(itr2.hasNext())
        {
            Student s=itr2.next();
            System.out.println(s);
        }
    }
    
    
}
