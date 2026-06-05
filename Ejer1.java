import java.util.ArrayList;
import java.util.Scanner;

public class Ejer1 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        ArrayList <String> nombres = new ArrayList<>();
        do {
            System.out.println("1. agregar nombres");
            System.out.println("2. eliminar nombre por posicion");
            System.out.println("3. Mostrar lista");
            System.out.println("4. Salir");
            System.out.println("Ingrese la opcion");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    agregarNombre(nombres);
                    break;
                case 2:
                    eliminarLista(nombres);
                    break;
                case 3:
                    mostarLista(nombres);
                    break;
                case 4:
                    System.out.println("Saliendo....");
                    break;

                default:
                    System.out.println("Opcion invalida intente de nuevo");
                    break;
            }

        } while (opcion != 4);
    }
    public static void agregarNombre (ArrayList <String> lista){
        String nombre;
        System.out.println("Ingrese el nombre: ");
        nombre = sc.next();
        lista.add(nombre);
    } 
    public static void eliminarLista(ArrayList <String> lista){
        String nombre;
        System.out.println("Que nombre deseas eliminar: ");
        nombre = sc.next();
        if(lista.contains(nombre)){
            lista.remove(nombre);
            System.out.println("Nombre eliminado correctamente");
        }else{
            System.out.println("El nombre no esta en la lista ");
        }
        
    }
    public static void mostarLista(ArrayList <String> lista){
        for (String string : lista) {
            System.out.println(string);
        }
    }
}
