package Ejercicio5;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;

        System.out.println("SISTEMA DE REGISTRO DE PUBLICACIONES");
        System.out.println("1. Registrar Libro");
        System.out.println("2. Registrar Disco");
        System.out.println("3. Registrar Video");
        System.out.print("Seleccione una opción: ");
        option = scanner.nextInt();
        scanner.nextLine(); 

        if (option == 1) {
                System.out.println("\nREGISTRO DE LIBRO");
                System.out.print("Título: ");
                String bookTitle = scanner.nextLine();
                System.out.print("Precio: ");
                double bookPrice = scanner.nextDouble();
                System.out.print("Número de páginas: ");
                int pageCount = scanner.nextInt();
                System.out.print("Año de publicación: ");
                int publicationYear = scanner.nextInt();

                Book myBook = new Book(pageCount, publicationYear);
                myBook.setTitle(bookTitle);
                myBook.setPrice(bookPrice);
                System.out.println("\nDATOS INGRESADOS: " + myBook);
        } else if (option == 2) {
                System.out.println("\nREGISTRO DE DISCO");
                System.out.print("Título: ");
                String discTitle = scanner.nextLine();
                System.out.print("Precio: ");
                double discPrice = scanner.nextDouble();
                System.out.print("Duración (minutos): ");
                float durationMinutes = scanner.nextFloat();

                Disc myDisc = new Disc(durationMinutes, discTitle, discPrice);
                System.out.println("\nDATOS INGRESADOS: " + myDisc);
        } else if (option == 3) {
                System.out.println("\nREGISTRO DE VIDEO");
                System.out.print("Título: ");
                String videoTitle = scanner.nextLine();
                System.out.print("Precio: ");
                double videoPrice = scanner.nextDouble();
                System.out.print("Duración (horas): ");
                float durationHours = scanner.nextFloat();
                
                System.out.println("Idioma (1. ESPAÑOL, 2. INGLES, 3. PORTUGUES): ");
                int languageOption = scanner.nextInt();
                LanguageType language = (languageOption == 2)
                        ? LanguageType.ENGLISH
                        : (languageOption == 3)
                            ? LanguageType.PORTUGUESE
                            : LanguageType.SPANISH;

                Video myVideo = new Video(durationHours, language, videoTitle, videoPrice);
                System.out.println("\nDATOS INGRESADOS: " + myVideo);
        } else {
                System.out.println("Opción no válida.");
        }

        scanner.close();
        System.out.println("\nProceso finalizado.");
    }
}