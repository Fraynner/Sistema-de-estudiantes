public class Estudiante {
    String nombre;
    int edad;
    String carrera;
    float promedio;

    public Estudiante (String nombre, int edad, String carrera, float promedio){
        this.nombre = nombre;
        this.edad = edad;
        this.carrera = carrera;
        this.promedio = promedio;
    }



    public void mostrarInfo(){
        System.out.println("Nombre de el estudiante: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }

    public boolean aprobado(){
         return promedio >= 3.0;
    }
    
}
