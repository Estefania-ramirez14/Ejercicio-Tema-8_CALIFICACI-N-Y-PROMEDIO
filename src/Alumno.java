public class Alumno {
    //Atributos
    private string nombre;
    private double [] calificaciones = new double [5];

    public Alumno(String nombre, double [] calificaciones) ´{
        this.nombre =nombre;

        //Calificaciones
        for (int i = 0; i < 5; i++) {
            this.calificaciones [i] = calificaciones[i];

        }
    }
}

//Calculo del promedio
