/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagonomina;

/**
 *
 * @author chach
 */
public class Desarollador extends Empleado {
    private String lenguajePrincipal;

    public Desarollador() {
    }

    public Desarollador(String nombre, int id, double salarioBase, String lenguajePrincipal) {
        super(nombre, id, salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public double calcularSalario() {
        double salarioFinal = super.getSalarioBase();
        
        if (this.lenguajePrincipal.equalsIgnoreCase("Python")) {
            salarioFinal += super.getSalarioBase() * 0.10;
        } else if (this.lenguajePrincipal.equalsIgnoreCase("Java")) {
            salarioFinal += super.getSalarioBase() * 0.15;
        }
        
        return salarioFinal;
    }
}