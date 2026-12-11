package preparationIntroductionToProgramingExam.day3Ejercicio1Enero2024;

import java.util.Scanner;

public class OrdenarApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array1 = null;
        int[] array2 = null;
        int opcion;
        do {
            menuOpciones();
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:

                    System.out.println("Cual es el tamaño del primer array: ");
                    int n = sc.nextInt(); //n = tamaño primer array
                    array1 = new int[n];
                    for (int i = 0; i < n; i++) {
                        System.out.println("Valor " + (i + 1));
                        array1[i] = sc.nextInt();
                        if (i != 0 && array1[i] < array1[i - 1]) {
                            System.out.println("El array debe de estar ordenado de forma ascendente. Repite el valor");
                            i--;
                        }
                    }
                    System.out.println("Cual es el tamaño del segundo array: ");
                    int m = sc.nextInt(); //m = tamaño segundo array
                    array2 = new int[m];
                    for (int i = 0; i < m; i++) {
                        System.out.println("Valor " + (i + 1));
                        array2[i] = sc.nextInt();
                        if (i != 0 && array2[i] < array2[i - 1]) {
                            System.out.println("El array debe de estar ordenado de forma ascendente. Repite el valor");
                            i--;
                        }
                    }
                    break;
                case 2:

                

                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3);


    }


    public static void menuOpciones() {
        System.out.println();
        System.out.println("Menú principal\n" +
                "1. Lectura y validación de datos\n" +
                "2. Mezcla lineal\n" +
                "3. Salir");
        System.out.print("Elige una opción:");
    }
}
