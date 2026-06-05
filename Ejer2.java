import java.util.ArrayList;
import java.util.Scanner;

public class Ejer2 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int numero;
        ArrayList<Integer> numeros = new ArrayList<>();
        do {
            System.out.println("Ingrese los numeros a la lista");
            System.out.println("-1 para parar");
            numero = sc.nextInt();

            if (numero != -1) {
                numeros.add(numero);

            }

        } while (numero != -1);
        mostrarLista(numeros);
        System.out.println();
        System.out.println("Numero mayor = " + numeroMayor(numeros));
        System.out.println("Numero menor = " +numeroMenor(numeros));
        System.out.println("Promedio = " + sacarPromedio(numeros));

    }

    public static float sacarPromedio(ArrayList<Integer> lista) {
        int suma = 0;
        for (Integer enteros : lista) {
            suma += enteros;
        }
        float promedio = (float) suma / lista.size();
        return promedio;
    }

    public static int numeroMayor(ArrayList<Integer> lista) {
        int mayor = lista.get(0);
        for (Integer integer : lista) {
            if (integer > mayor) {
                mayor = integer;
            }
        }
        return mayor;
    }

    public static int numeroMenor(ArrayList<Integer> lista) {
        int menor = lista.get(0);
        for (Integer integer : lista) {
            if (integer < menor) {
                menor = integer;
            }
        }
        return menor;
    }

    public static void mostrarLista(ArrayList<Integer> lista) {
        for (Integer integer : lista) {
            System.out.print(integer + " " + " \t");
        }
    }

}
