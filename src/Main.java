//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Estudiante E1 = new Estudiante("Sofia", 3.5, 3.9, 4.5);
        E1.mostrarInfo();
        System.out.println("El promedio es: "+E1.promedioNotas());
        //Calcular promedio
        System.out.println(E1.estaAprobado(3.0));


        Estudiante e2 = new Estudiante("laura");
        e2.asignarNotas(2.9,3.0,2.1);
        e2.mostrarInfo();
        System.out.println("El promedio es : "+ e2.promedioNotas());
        System.out.println(e2.estaAprobado(3.0));






    }
}