package library;


import library.exceptions.NumberFormatException;
import library.repository.Library;
import library.service.Librarian;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();
    private static Librarian librarian = new Librarian(library);
    public static void main(String[] args) throws NumberFormatException{


        System.out.println("Выберите действие:" +"\n1-Вывести каталог"+
                "\n2-Добавить объект"+"\n3-Выдать объект"+
                "\n4-Вернуть объект" +"\n5-Выход");


        boolean running = true;

        while(running){
                int choice = Integer.parseInt(scanner.nextLine());
                switch(choice){

                    case 1 :
                        librarian.getAll();
                        break;

                    case 2 :
                        System.out.println("Введите название книги для пополнения библиотеки ассортиментом: ");
                        String title = scanner.nextLine();
                        System.out.println("Введите автора книги: ");
                        String author = scanner.nextLine();
                        System.out.println("Введите количество копий книги: ");
                        int copies = Integer.parseInt(scanner.nextLine());
                        librarian.add(title,author,copies);
                        break;


                    case 3 :
                        System.out.println("Введите название книги для выдачи: ");
                        String titleToTake = scanner.nextLine();
                        librarian.take(titleToTake);
                        break;


                    case 4 :
                        System.out.println("Введите название книги для возврата: ");
                        String titleToReturn = scanner.nextLine();
                        librarian.returnBook(titleToReturn);
                        break;


                    case 5 :
                        System.out.println("Выход");
                        running = false;
                        break;
                    default:
                        throw new NumberFormatException("Вы ввели несуществующий пункт меню");

                }
            }





    }
}
