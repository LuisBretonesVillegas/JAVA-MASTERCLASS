package preparationIntroductionToProgramingExam.day1MenuYLecturaValidadaDeAleatorizarApp;

import java.util.Scanner;

public class AleatorizarApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] array = null; //para que se guarde el array fuera del bucle
        int opcion;
        do {
            mostrarMenu(); //el menú aparece cada vez que acaba una opción.
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Introduce el tamaño del array:");
                    int tamano = sc.nextInt();
                    array = new int[tamano];
                    System.out.println("Introduce los " + tamano + " números del array:");
                    for (int i = 0; i < tamano; i++) {
                        System.out.println("Valor " + (i + 1));
                        array[i] = sc.nextInt();
                        if (array[i] < 1 || array[i] > 100) {
                            System.out.println("El array tiene que estar entre 1 y 100. Inténtelo de nuevo.");
                            i--;
                        }
                    }
                    break;
                case 2:
                    break;
                case 3:
                    System.out.println("Saliendo del programa...");
                    break;
            }
        } while (opcion != 3);

        sc.close();
        ;
    }

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("Menú principal\n" +
                "1. Lectura y validación de datos\n" +
                "2. Aleatorizar array\n" +
                "3. Salir");
        System.out.print("Elige una opción:");
    }
}
