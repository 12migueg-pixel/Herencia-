public class EmpleadoAdministrador extends Empleado {

    private double bonificacion;

    public EmpleadoAdministrador(String id, String nombre, int edad, double salarioBase, double bonificacion) {
        super(id, nombre, edad, salarioBase);
        this.bonificacion = bonificacion;
    }

    public double getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(double bonificacion) {
        this.bonificacion = bonificacion;
    }

    @Override
    public String toString() {
        return "EmpleadoAdministrador{" +
                "bonificacion=" + bonificacion +
                ", identificacion='" + identificacion + '\'' +
                ", nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", salarioBase=" + salarioBase +
                '}';
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonificacion;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Bonificación: " + bonificacion);
        System.out.println("Salario final: " + calcularSalario());
    }
}