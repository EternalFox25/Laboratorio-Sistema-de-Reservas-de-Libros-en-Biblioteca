import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import Users.*;

public class Main {
    
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in); // Create a Scanner object
        ArrayList<Book> LibraryBooks = new ArrayList<>();// creamos el array
        // populamos el array
        LibraryBooks.add(new Book("Cien años de soledad"));
        LibraryBooks.add(new Book("El señor de los anillos"));
        LibraryBooks.add(new Book("Hamlet", false));
        LibraryBooks.add(new Book("1984"));
        LibraryBooks.add(new Book("Orgullo y prejuicio"));
        LibraryBooks.add(new Book("Crimen y castigo", false));
        LibraryBooks.add(new Book("Ulises"));
        LibraryBooks.add(new Book("Don Quijote de la Mancha"));
        LibraryBooks.add(new Book("El retrato de Dorian Gray"));
        LibraryBooks.add(new Book("El Principito"));
        LibraryBooks.add(new Book("La Odisea"));

        // creamos los usuarios
        Reader readerSofia = new Reader("Sofia", null);
        LibraryAssistant libAsDiego = new LibraryAssistant("Diego");
        WebAdmin webAdminLucia = new WebAdmin("Lucia");
        String line = "-----------------------------------------------------";// separador standar
        String choise;
        int counter = 1;
        int selectedBook = 0;

        do {
            Collections.sort(LibraryBooks, (b1, b2) -> Boolean.compare(b2.getAvailable(), b1.getAvailable()));//true ones first
            System.err.println("WELCOME TO THE LIBRARY\nWho is there?\n1. Sofia\n2. Diego\n3. Lucia\n4. Salir");
            choise = scan.nextLine();
            switch (choise) {
                case "1":// if user is Sofia this case is working corr for now.
                counter = 1;
                    System.err.println(line + "\nWhat book do you want to check out?\n" + line);
                    for (Book book : LibraryBooks) {// show available books
                        if (book.getAvailable()) {
                            System.err.println(counter + ". " + book.getName());
                            counter++;
                        } // end if
                    } // end for each
                    selectedBook = scan.nextInt();
                    selectedBook = selectedBook - 1;
                    System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                    scan.nextLine();// buffer por tener un .nextInt() antes
                    if (scan.nextLine().contains("y")) {
                        LibraryBooks.get(selectedBook).setavailable(false);
                        System.err.println(line + "\n" + readerSofia.ShowUser());
                        readerSofia.reserveBook(LibraryBooks.get((selectedBook)).getName());
                        break;
                    } else {
                        System.err.println("Please start the process again");
                        break;
                    }
                case "2":// if user is diego
                    counter = 1;
                    selectedBook = 0;
                    System.err.println(line + "\nWhat book do you want check?\n" + line + "\n1. Books Available\n2. Books Unavailable");
                
                    switch (scan.nextInt()) {
                        case 1:
                            System.err.println(line + "\nThe books that are available are:");
                            for (Book book : LibraryBooks) {// show available books
                                if (book.getAvailable()) {
                                    System.err.println(counter + ". " + book.getName());
                                    counter++;
                                } // end if
                            } // end foreach
                            System.err.println(line + "\nWhat book do you want to check out?\n" + line);
                            selectedBook = scan.nextInt();
                            selectedBook = selectedBook - 1;
                            System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                            scan.nextLine();// buffer por tener un .nextInt() antes
                            if (scan.nextLine().contains("y")) {
                                LibraryBooks.get(selectedBook).setavailable(false);
                                System.err.println(line + "\n" + libAsDiego.ShowUser());
                                libAsDiego.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), false);
                                scan.nextLine();//buffer
                                break;
                            } else {
                                System.err.println("Please start the process again");
                                break;
                            }//end if else
                        case 2:
                            Collections.sort(LibraryBooks, (b1, b2) -> Boolean.compare(b1.getAvailable(), b2.getAvailable()));//the false ones first
                            System.err.println(line + "\nThe books that are unavailable are:");
                            for (Book book : LibraryBooks) {// show available books
                                if (!book.getAvailable()) {
                                    System.err.println(counter + ". " + book.getName());
                                    counter++;
                                } // end if
                            } // end foreach

                            System.err.println(line + "\nWhat book do you want to make available?\n" + line);
                            selectedBook = scan.nextInt() - 1; //-1 por el index
                            System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                            scan.nextLine();// buffer por tener un .nextInt() antes
                            if (scan.nextLine().contains("y")) {
                                LibraryBooks.get(selectedBook).setavailable(true);
                                System.err.println(line + "\n" + libAsDiego.ShowUser());
                                libAsDiego.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), true);
                                scan.nextLine();//buffer
                                break;
                            } else {
                                System.err.println("Please start the process again");
                                break;
                            }//end if else

                        default:
                            System.err.println("You must select a valid answer");
                            break;
                    }// end switch
                case "3":// if user is lucia
                    counter = 1;
                    selectedBook = 0;
                    System.err.println(line + "\nWhat book do you want check?\n" + line + "\n1. Books Available\n2. Books Unavailable\n3. Reserve a book");
                
                    switch (scan.nextInt()) {
                        case 1:
                            System.err.println(line + "\nThe books that are available are:");
                            for (Book book : LibraryBooks) {// show available books
                                if (book.getAvailable()) {
                                    System.err.println(counter + ". " + book.getName());
                                    counter++;
                                } // end if
                            } // end foreach
                            System.err.println(line + "\nWhat book do you want to check out?\n" + line);
                            selectedBook = scan.nextInt();
                            selectedBook = selectedBook - 1;
                            System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                            scan.nextLine();// buffer por tener un .nextInt() antes
                            if (scan.nextLine().contains("y")) {
                                LibraryBooks.get(selectedBook).setavailable(false);
                                System.err.println(line + "\n" + webAdminLucia.ShowUser());
                                webAdminLucia.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), false);
                                scan.nextLine();//buffer
                                break;
                            } else {
                                System.err.println("Please start the process again");
                                break;
                            }//end if else
                        case 2:
                            Collections.sort(LibraryBooks, (b1, b2) -> Boolean.compare(b1.getAvailable(), b2.getAvailable()));//the false ones first
                            System.err.println(line + "\nThe books that are unavailable are:");
                            for (Book book : LibraryBooks) {// show available books
                                if (!book.getAvailable()) {
                                    System.err.println(counter + ". " + book.getName());
                                    counter++;
                                } // end if
                            } // end foreach

                            System.err.println(line + "\nWhat book do you want to make available?\n" + line);
                            selectedBook = scan.nextInt() - 1; //-1 por el index
                            System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                            scan.nextLine();// buffer por tener un .nextInt() antes
                            if (scan.nextLine().contains("y")) {
                                LibraryBooks.get(selectedBook).setavailable(true);
                                System.err.println(line + "\n" + webAdminLucia.ShowUser());
                                webAdminLucia.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), true);
                                scan.nextLine();//buffer
                                break;
                            } else {
                                System.err.println("Please start the process again");
                                break;
                            }//end if else

                        default:
                            System.err.println("You must select a valid answer");
                            break;
                    }// end switch
                case "4":// we close the app
                    System.out.println("Exiting application.");
                    break;
                default:// si el usuario escribe otro numero que no sea 1, 2 o 3
                    System.err.println("Who is there?\n1. Sofia\n2. Diego\n3. Lucia\n4. Salir");
                    choise = "5";// decimos que se tiene que repetir el do
            }// end switch
        } while (!choise.equals("4"));
        System.err.println("Thaks for visiting the library");
        scan.close(); // cerramos el scaner
        /*

         * // return webAdminLucia
         * System.err.println(line + "\n" + webAdminLucia.ShowUser());
         * webAdminLucia.reserveBook("Cien años de soledad");
         * webAdminLucia.modifyAvailability("Cien años de soledad", true);
         * webAdminLucia.modifyAvailability("Cien años de soledad", false);
         */
    }
}