import java.util.Scanner;

public class Ejercicio1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int [][] matriz = new int[4][4];
        System.out.println("Ingrese los valores de la matriz ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz.length; j++) {
                 matriz[i][j] = sc.nextInt();
            }
        }
        mostrarMatriz(matriz);
        sumaFila(matriz);
        sumaColumna(matriz);
        System.out.println(numeroMayor(matriz));
    }
    public static void mostrarMatriz(int matrix[][]){
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
    

    public static void sumaFila(int[][] matrix){
        for (int i = 0; i < matrix.length; i++) {
            int suma = 0;
            for (int j = 0; j < matrix.length; j++) {
                suma += matrix[i][j];
            }
            System.out.println("La suma de la fila " + i + " es igual a " + suma);
        }
        
    }
    public static void sumaColumna(int[][] matrix){
        for (int j = 0; j < matrix.length; j++) {
            int suma = 0;
            for (int i = 0; i < matrix.length; i++) {
                suma += matrix[i][j];
            }
            System.out.println("La suma de la columna " + j + " es igual a " + suma);
        }
        
    }
    public static int numeroMayor (int[][] matrix){
        int mayor = matrix[0][0];
        int columna = 0;
        int fila = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if(matrix[i][j] > mayor){
                    mayor = matrix[i][j];
                    fila = i;
                    columna = j;
                }
            }
        }
        System.out.println("El numero mayor es " + mayor + " en la columna " + columna + " la fila " + fila);
        return mayor;
    }
}
