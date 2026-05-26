public class Alumno {
    //Atributos
    private String nombre;
    private double[] calificaciones = new double[5];


    //Constructor
    public Alumno(String nombre, double [] calificaciones) {
    this.nombre = nombre;
    this.calificaciones = calificaciones;
    }

    //Metodo 1; calcular promedio
    public double calcularPromedio (double [] calificaciones) {
        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++) {
         suma += calificaciones [i];
        }
        return suma/ calificaciones.length;
    }
    //metodo 2; obtener las calificaciones
    public char obtenerCalificacion (double promedio) {
        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }
    //metodo 3; Impresion de resultados
    public void imprimirResultados (String nombre, double promedio, char calificacion) {
        System.out.println("Nombre del alumno:" + nombre);
        System.out.println("Calificacion 1:" + calificaciones[0]);
        System.out.println("Calificacion 2:" + calificaciones[1]);
        System.out.println("Calificacion 3:" + calificaciones[2]);
        System.out.println("Calificacion 4:" + calificaciones[3]);
        System.out.println("Calificacion 5:" + calificaciones[4]);
        System.out.println("Promedio:" + promedio);
        System.out.println("Calificacion: " + calificacion);
    }
    public static void main (String [] args) {
        double [] calificaciones = {92, 86, 75, 62, 55};

        Alumno alumno = new Alumno("Estefania Ramirez", calificaciones);

        double promedio = alumno.calcularPromedio(calificaciones);
        char calificacion = alumno.obtenerCalificacion(promedio);

        alumno.imprimirResultados("Estefania Ramirez", promedio, calificacion);

    }
}

