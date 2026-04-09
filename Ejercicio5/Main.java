package Ejercicio5;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        System.out.println("SISTEMA DE REGISTRO DE PUBLICACIONES");
        System.out.println("1. Registrar Libro");
        System.out.println("2. Registrar Disco");
        System.out.println("3. Registrar Video");
        System.out.print("Seleccione una opción: ");
        opcion = sc.nextInt();
        sc.nextLine(); 

        switch (opcion) {
            case 1:
                System.out.println("\nREGISTRO DE LIBRO");
                System.out.print("Título: ");
                String titL = sc.nextLine();
                System.out.print("Precio: ");
                double preL = sc.nextDouble();
                System.out.print("Número de páginas: ");
                int pagL = sc.nextInt();
                System.out.print("Año de publicación: ");
                int anioL = sc.nextInt();

                Libro myLibro = new Libro(pagL, anioL);
                myLibro.setTitulo(titL);
                myLibro.setPrecio(preL);
                System.out.println("\nDATOS INGRESADOS: " + myLibro);
                break;

            case 2:
                System.out.println("\nREGISTRO DE DISCO");
                System.out.print("Título: ");
                String titD = sc.nextLine();
                System.out.print("Precio: ");
                double preD = sc.nextDouble();
                System.out.print("Duración (minutos): ");
                float durD = sc.nextFloat();

                Disco myDisco = new Disco(durD, titD, preD);
                System.out.println("\nDATOS INGRESADOS: " + myDisco);
                break;

            case 3:
                System.out.println("\nREGISTRO DE VIDEO");
                System.out.print("Título: ");
                String titV = sc.nextLine();
                System.out.print("Precio: ");
                double preV = sc.nextDouble();
                System.out.print("Duración (horas): ");
                float durV = sc.nextFloat();
                
                System.out.println("Idioma (1. ESPAÑOL, 2. INGLES, 3. PORTUGUES): ");
                int opId = sc.nextInt();
                TipoIdioma idioma = (opId == 2) ? TipoIdioma.INGLES : (opId == 3) ? TipoIdioma.PORTUGUES : TipoIdioma.ESPAÑOL;

                Video myVideo = new Video(durV, idioma, titV, preV);
                System.out.println("\nDATOS INGRESADOS: " + myVideo);
                break;

            default:
                System.out.println("Opción no válida.");
                break;
        }

        sc.close();
        System.out.println("\nProceso finalizado.");
    }
}