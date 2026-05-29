/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.carritodecompras.recordd;

/**
 *
 * @author AKRU
 */
public record Product(String name, float Price) {

    public Product  {
        if (Price < 0) {

            System.out.println("No se puede ingresar valores negativo");

        }

    }

    public String displayInfo() {

        return "name:" + name + "price " + Price;
    }

}
