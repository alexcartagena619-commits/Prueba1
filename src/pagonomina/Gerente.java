/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagonomina;

/**
 *
 * @author chach
 */
public class Gerente extends Empleado {
    private double bonoGerencial;

    public Gerente() {
    }

    public Gerente(String nombre, int id, double salarioBase, double bonoGerencial) {
        super(nombre, id, salarioBase);
        this.bonoGerencial = bonoGerencial;
    }

    public double getBonoGerencial() {
        return bonoGerencial;
    }

    public void setBonoGerencial(double bonoGerencial) {
        this.bonoGerencial = bonoGerencial;
    }

    @Override
    public double calcularSalario() {
        return super.getSalarioBase() + this.bonoGerencial;
    }
}