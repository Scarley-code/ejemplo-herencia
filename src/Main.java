public class Main {
    public static void main(String[] args) {
        Empleado empleado = new Empleado("Ana", 1000);
        Programador programador = new Programador("Alex", 1900, "JavaScript");
        Gerente gerente = new Gerente("Manuel", 1700, "IT");

        System.out.println(empleado);
        System.out.println("Salario: " + empleado.calcularSalario());

        System.out.println(programador);
        System.out.println("Salario: " + programador.calcularSalario());

        System.out.println(gerente);
        System.out.println("Salario: " + gerente.calcularSalario());
    }
}