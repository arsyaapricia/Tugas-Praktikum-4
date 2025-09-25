/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum4;

/**
 *
 * @author User
 */
public class kubus extends BangunRuang {
    private double sisi;
    
    public kubus(double sisi) {
        this.sisi = sisi;
    }
    @Override
    public double Volume() {
        return sisi * sisi * sisi;
    }
    @Override
    public double LuasPermukaan() {
        return 6 * (sisi * sisi);
    }
    
}
