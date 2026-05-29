/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.carritodecompras;

import ec.edu.espoch.carritodecompras.recordd.Person;
import ec.edu.espoch.carritodecompras.recordd.Product;


/**
 *
 * @author AKRU
 */
public class CarOfBought {
     
    public static void main (String[] arg){
    /*Person person = new Person ("Josue",21);
       System.out.println("data name"+person.name());
        System.out.println("data age"+person.age());*/
        
      Product product = new Product ("Maiz",-20);
      product.displayInfo();
    }
}
