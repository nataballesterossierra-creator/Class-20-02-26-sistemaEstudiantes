public class Estudiante {

    private String nombre;
    private double Nota1;
    private double Nota2;
    private double Nota3;

    public Estudiante() {
    }

    public Estudiante(String nombre, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        Nota1 = nota1;
        Nota2 = nota2;
        Nota3 = nota3;
    }

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota1() {
        return Nota1;
    }

    public void setNota1(double nota1) {
        Nota1 = nota1;
    }

    public double getNota2() {
        return Nota2;
    }

    public void setNota2(double nota2) {
        Nota2 = nota2;
    }

    public double getNota3() {
        return Nota3;
    }

    public void setNota3(double nota3) {
        Nota3 = nota3;
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", Nota1=" + Nota1 +
                ", Nota2=" + Nota2 +
                ", Nota3=" + Nota3 +
                '}';
    }


    /*Metodos Propios*/
    //sin parametros sin retorno
    public void mostrarInfo(){
        System.out.println("Nombre: "+ this.getNombre());
        System.out.println("Nota 1: "+this.getNota1());
        System.out.println("Nota 2: "+this.getNota2());
        System.out.println("Nota 3: "+this.getNota3());

    }
    //sin retorno con parametros
    public void asignarNotas(double n1, double n2, double n3){
        this.Nota1=n1;
        this.Nota2=n2;
        this.Nota3=n3;

    }
    //con retorno sin parametros
    public double promedioNotas(){

        return (this.Nota1+ this.Nota2+this.Nota3)/3;

    }
    //con retornos con parametros
    public String estaAprobado(double notaMinima){
        double promedio = promedioNotas();
        if(promedio >= notaMinima){
           return "ESTUDIANTE APROBADO";
        }else{
            return "ESTUDIANTE REPROBADO";

        }
    }
}
