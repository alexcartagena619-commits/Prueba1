/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pagonomina;

/**
 *
 * @author chach
 */
public class PagoNomina {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado[] listaNomina = generarEmpleados();

        System.out.println("--- SALARIOS MENSUALES ---");
        for (Empleado listaNomina1 : listaNomina) {
            String tipo = "Empleado";
            if (listaNomina1 instanceof Desarollador des) {
                tipo = "Desarrollador " + des.getLenguajePrincipal();
            }
            System.out.println("ID: " + listaNomina1.getId() + " | Tipo: " + tipo + " | Nombre: " + listaNomina1.getNombre() + " | Salario Base: $" + listaNomina1.getSalarioBase() + " | Salario Final: $" + listaNomina1.calcularSalario());
        }
    }

    public static Empleado[] generarEmpleados() {
        Empleado[] lista = new Empleado[20];

        for (int i = 0; i < 20; i++) {
            if (i % 2 == 0) {
                lista[i] = new Desarollador("Desarrollador " + (i + 1), 100 + i, 800.0, "Java");
            } else {
                lista[i] = new Desarollador("Desarrollador " + (i + 1), 100 + i, 800.0, "Python");
            }
        }

        return lista;
    }
}