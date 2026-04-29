import java.util.LinkedHashMap;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hash;

/**
 *
 * @author ayudo
 */
public class Hash {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
            LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();

hm.put("physics",12);
hm.put("Chemistry",13);
hm.put("Maths",14);
hm.put("Hindi",20);
hm.put("English",11);


for (String key : hm.keySet()) {
 System.out.println(key + "->" + hm.get(key));
    }
    }
    
}
