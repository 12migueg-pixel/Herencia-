//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        List<Empleado> lstEmpleados = new ArrayList<>();

        int op;

        do{

            System.out.println("1. Crear Empleado administrador");
            System.out.println("2. Crear Empleado de ventas");
            System.out.println("3. Crear Empleado por horas");
            System.out.println("4. mostrar");
            System.out.println("5. buscar");

            op = sc.nextInt();
            switch (op){

                case 1:
                    System.out.println("1.Crear Empleado administrador");

                    System.out.println("Ingrese el Nombre");
                    String nombre1= sc.next();

                    System.out.println("Ingrese la edad");
                    int edad1 = sc.nextInt();

                    System.out.println("Ingrese Salario base ");
                    double salarioBase1  = sc.nextDouble();

                    System.out.println("Ingrese bonificacion");
                    double bonificacion = sc.nextDouble();


                    EmpleadoAdministrador ed1 = new EmpleadoAdministrador(nombre1, edad1, salarioBase1,bonificacion );
                    lstEmpleados.add(ed1);
                    break;

                case 2:

                    System.out.println("2.Crear Empleado ventas");

                    System.out.println("Ingrese el Nombre");
                    String nombre2 = sc.next();

                    System.out.println("Ingrese la edad");
                    int edad2 = sc.nextInt();

                    System.out.println("Ingrese Salario base ");
                    double salarioBase2  = sc.nextDouble();

                    System.out.println("Ingrese comosion");
                    double comision  = sc.nextDouble();

                    System.out.println("Ingrese total de ventas");
                    double totalVentas = sc.nextDouble();

                    EmpleadoVentas eh1 = new EmpleadoVentas(nombre2, edad2, salarioBase2,comision, totalVentas);


                    lstEmpleados.add(eh1);
                    break;

                case 3:

                    System.out.println("3.Crear Empleado Horas");

                    System.out.println("Ingrese el Nombre");
                    String nombre3 = sc.next();

                    System.out.println("Ingrese la edad");
                    int edad3 = sc.nextInt();

                    System.out.println("Ingrese Salario base ");
                    double salarioBase3  = sc.nextDouble();

                    System.out.println("Ingrese Horas Trabajadas");
                    double horasTrabajadas  = sc.nextDouble();

                    System.out.println("Ingrese Valor Hora");
                    double valorHoras = sc.nextDouble();

                    EmpleadoVentas el1 = new EmpleadoVentas(nombre3, edad3, salarioBase3, horasTrabajadas, valorHoras);


                    lstEmpleados.add(el1);
                    break;




















            }









        } while (op!=7);























    }
}