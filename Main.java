import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import Users.*;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in); // Create a Scanner object
        ArrayList<Book> LibraryBooks = new ArrayList<>();// creamos el array populamos el array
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
        String choice;//for the switch
        int counter = 1;//for printing the numbers when showing the lists
        int selectedBook = 0;//catches what book the user wants 
        int scannerChoice;//another val for saving the scanner 

        do {
            Collections.sort(LibraryBooks, (b1, b2) -> Boolean.compare(b2.getAvailable(), b1.getAvailable()));//sorts the array so the true ones go first
            System.err.println("WELCOME TO THE LIBRARY\nWho is there?\n1. Sofia\n2. Diego\n3. Lucia\n4. Salir");//presents options
            choice = scan.nextLine();//we save the choice
            switch (choice) {//start the switch
                case "1":// if user is Sofia
                    counter = 1;//we reset counter to 1
                    System.err.println(line + "\nWhat book do you want to check out?\n" + line);
                    for (Book book : LibraryBooks) {// show available books
                        if (book.getAvailable()) {//if the book is available
                            System.err.println(counter + ". " + book.getName());//we show it
                            counter++;//we add one to counter so the options show correctly
                        } // end if
                    } // end for each
                    selectedBook = scan.nextInt() - 1;//we save what book they want and -1 so the index is correct
                    System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                    scan.nextLine();// buffer por tener un .nextInt() antes
                    if (scan.nextLine().contains("y")) {//if it is correct
                        LibraryBooks.get(selectedBook).setAvailable(false);//we set the selected book as unavailable
                        System.err.println(line + "\n" + readerSofia.ShowUser());//call ShowUser for readerSofia
                        readerSofia.reserveBook(LibraryBooks.get((selectedBook)).getName());//call method reserveBook for readerSofia
                        System.err.println(line);
                        break;
                    } else {
                        System.err.println("Please start the process again");
                        break;
                    }
                case "2":// if user is diego
                    counter = 1;
                    System.err.println(line + "\nWhat book do you want check?\n" + line + "\n1. Books Available\n2. Books Unavailable");//options
                    scannerChoice = scan.nextInt();//save the choice
                    if (scannerChoice == 1) {//Books Available choice
                        System.err.println(line + "\nThe books that are available are:");
                        for (Book book : LibraryBooks) {// show available books
                            if (book.getAvailable()) {//if the book is available
                                System.err.println(counter + ". " + book.getName());//shows name
                                counter++;
                            } // end if
                        } // end foreach
                        System.err.println(line + "\nWhat book do you want to check out?\n" + line);
                        selectedBook = scan.nextInt()-1;//save -1 so the index is correct
                        System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                        scan.nextLine();// buffer por tener un .nextInt() antes
                        if (scan.nextLine().contains("y")) {//if correct
                            LibraryBooks.get(selectedBook).setAvailable(false);//set available to false
                            System.err.println(line + "\n" + libAsDiego.ShowUser());//call ShowUser method for libAsDiego
                            libAsDiego.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), false);//call the method modifyAvailability 
                            System.err.println(line);
                            break;
                        } else {
                            System.err.println("Please start the process again");
                            break;
                        } // end if else
                    } else if (scannerChoice == 2) {//Books Unavailable choice
                        Collections.sort(LibraryBooks, (b1, b2) -> Boolean.compare(b1.getAvailable(), b2.getAvailable()));// the false ones first
                        System.err.println(line + "\nThe books that are unavailable are:" + line); 
                        for (Book book : LibraryBooks) {// show unavailable books
                            if (!book.getAvailable()) {//if the books are unavailable
                                System.err.println(counter + ". " + book.getName());//show the name
                                counter++;
                            } // end if
                        } // end foreach
                        System.err.println(line + "\nWhat book do you want to make available?\n" + line);
                        selectedBook = scan.nextInt() - 1; // -1 por el index
                        System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                        scan.nextLine();// buffer por tener un .nextInt() antes
                        if (scan.nextLine().contains("y")) {//if correct
                            LibraryBooks.get(selectedBook).setAvailable(true); //set the book available to true 
                            System.err.println(line + "\n" + libAsDiego.ShowUser());//call method ShowUser for libAsDiego
                            libAsDiego.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), true);//call method modifyAvailability for libAsDiego
                            System.err.println(line);
                            break;
                        } else {
                            System.err.println("Please start the process again");
                            break;
                        } // end if else
                    } else {
                        System.err.println("You must select a valid answer");
                        break;
                    } // end if else
                case "3":// if user is lucia
                    counter = 1;
                    System.err.println(line + "\nWhat book do you want check?\n" + line + "\n1. Books Available\n2. Books Unavailable\n3. Reserve a book");
                    scannerChoice = scan.nextInt(); //save choice
                    if (scannerChoice == 1) {//Books Available choice
                        System.err.println(line + "\nThe books that are available are:");
                        for (Book book : LibraryBooks) {// show available books
                            if (book.getAvailable()) {//if the book is available
                                System.err.println(counter + ". " + book.getName());//show name
                                counter++;
                            } // end if
                        } // end foreach
                        System.err.println(line + "\nWhat book do you want to check out?\n" + line);
                        selectedBook = scan.nextInt() - 1;//-1 to index correctly
                        System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                        scan.nextLine();// buffer por tener un .nextInt() antes
                        if (scan.nextLine().contains("y")) {//if correct
                            LibraryBooks.get(selectedBook).setAvailable(false);//set to false
                            System.err.println(line + "\n" + webAdminLucia.ShowUser());//call ShowUser for webAdminLucia
                            webAdminLucia.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), false);//call modifyAvailability for webAdminLucia
                            break;
                        } else {
                            System.err.println("Please start the process again");
                            break;
                        } // end if else
                    } else if (scannerChoice == 2) {
                        Collections.sort(LibraryBooks, (b1, b2) -> Boolean.compare(b1.getAvailable(), b2.getAvailable()));// the false ones first
                        System.err.println(line + "\nThe books that are unavailable are:");
                        for (Book book : LibraryBooks) {// show available books
                            if (!book.getAvailable()) {//if not available
                                System.err.println(counter + ". " + book.getName());// show name
                                counter++;
                            } // end if
                        } // end foreach
                        System.err.println(line + "\nWhat book do you want to make available?\n" + line);
                        selectedBook = scan.nextInt() - 1; // -1 por el index
                        System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName() + "\nIs this correct? (Y)es, (N)o");
                        scan.nextLine();// buffer por tener un .nextInt() antes
                        if (scan.nextLine().contains("y")) {//if correct
                            LibraryBooks.get(selectedBook).setAvailable(true);//change to true
                            System.err.println(line + "\n" + webAdminLucia.ShowUser());//call ShowUser for webAdminLucia
                            webAdminLucia.modifyAvailability(LibraryBooks.get((selectedBook)).getName(), true);//call modifyAvailability for webAdminLucia
                            break;
                        } else {
                            System.err.println("Please start the process again");
                            break;
                        } // end if else
                    } else if (scannerChoice == 3) {
                        counter = 1;
                        System.err.println(line + "\nWhat book do you want to reserve?\n" + line);
                        for (Book book : LibraryBooks) {// show available books
                            if (book.getAvailable()) {
                                System.err.println(counter + ". " + book.getName());
                                counter++;
                            } // end if
                        } // end for each
                        selectedBook = scan.nextInt();
                        selectedBook = selectedBook - 1;
                        System.err.println("You have selected: " + LibraryBooks.get((selectedBook)).getName()
                                + "\nIs this correct? (Y)es, (N)o");
                        scan.nextLine();// buffer por tener un .nextInt() antes
                        if (scan.nextLine().contains("y")) {
                            LibraryBooks.get(selectedBook).setAvailable(false);
                            System.err.println(line + "\n" + webAdminLucia.ShowUser());
                            webAdminLucia.reserveBook(LibraryBooks.get((selectedBook)).getName());
                            break;
                        } else {
                            System.err.println("Please start the process again");
                            break;
                        }
                    } else {
                        System.err.println("You must select a valid answer");
                        break;
                    }

                case "4":// we close the app
                    System.out.println("Exiting application.");
                    break;
                default:// si el usuario escribe otro numero que no sea 1, 2 o 3
                    System.err.println("Who is there?\n1. Sofia\n2. Diego\n3. Lucia\n4. Salir");
                    choice = "5";// decimos que se tiene que repetir el do
            }// end switch
        } while (!choice.equals("4"));
        System.err.println("Thaks for visiting the library");
        scan.close(); // cerramos el scaner
        /*Por cuanto se repite el código dentro de las estructuras repeat se podrían cambiar a un método y
         llamarlo así, lo que ahorraría mucho espacio*/
    }//end static void main
}//end Main