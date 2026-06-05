import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        ArrayList<Estudiante> estudiantes = new ArrayList<>();
        do {
            System.out.println("1. Para agregar estudiante");
            System.out.println("2. Mostar lista de estudiantes");
            System.out.println("3. Mostrar estudiantes aprobados");
            System.out.println("4. Mostrar estudiantes reprobados");
            System.out.println("0. Salir");
            System.out.println("Ingrese la opcion");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    agregarEstudiante(estudiantes);
                    break;
                case 2:
                    mostrarLista(estudiantes);
                    break;
                case 3:
                    estudiantesAprobados(estudiantes);
                    break;
                case 4:
                    estudiantesReprobados(estudiantes);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida intente de nuevo");
                    break;
            }

        } while (opcion != 0);

    }

    public static void agregarEstudiante(ArrayList<Estudiante> lista) {
        System.out.println("Ingrese el nombre: ");
        String nombre = sc.next();
        System.out.println("Ingrese la edad: ");
        int edad = sc.nextInt();
        System.out.println("Ingrese la carrera: ");
        String carrera = sc.next();
        System.out.println("Ingrese el promedio: ");
        float promedio = sc.nextFloat();

        lista.add(new Estudiante(nombre, edad, carrera, promedio));
        System.out.println("Estudiante agregado correctamente ");
    }

    public static void mostrarLista(ArrayList<Estudiante> lista) {
        if (lista.isEmpty()) {
        System.out.println("No hay estudiantes registrados");
        return;
    }
        for (Estudiante estudiante : lista) {
            estudiante.mostrarInfo();
            if (estudiante.aprobado()) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Reprobado");
            }
        }
    }

    public static void estudiantesAprobados(ArrayList<Estudiante> lista) {
        if (lista.isEmpty()) {
        System.out.println("No hay estudiantes registrados");
        return;
    }
        for (Estudiante estudiante : lista) {
            if (estudiante.aprobado()) {
                estudiante.mostrarInfo();
            }
        }
    }

    public static void estudiantesReprobados(ArrayList<Estudiante> lista) {
        if (lista.isEmpty()) {
        System.out.println("No hay estudiantes registrados");
        return;
    }
        for (Estudiante estudiante : lista) {
            if (!(estudiante.aprobado())) {
                estudiante.mostrarInfo();
            }
        }
    }

}
