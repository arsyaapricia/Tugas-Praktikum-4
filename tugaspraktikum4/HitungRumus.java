/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugaspraktikum4;

/**
 *
 * @author User
 */
public class HitungRumus {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        BangunRuang balok = new balok(5, 6, 2);
        BangunRuang kubus = new kubus(4);
        
        System.out.println("---Balok---");
        System.out.println("Volume balok: " + balok.Volume());
        System.out.println("Luas Permukaan balok: " + balok.LuasPermukaan());
        
        System.out.println("\n---Kubus---");
        System.out.println("Volume kubus: " + kubus.Volume());
        System.out.println("Luas Permukaan kubus: " + kubus.LuasPermukaan());
    }
    
}
