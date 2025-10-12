package library;

import library.exceptions.ItemNotFoundException;
import library.exceptions.NoAvailableCopiesException;
import library.model.Book;
import library.repository.Library;
import library.service.Librarian;

import java.util.Scanner;

public class Main {
    private static final Library library = new Library();
    private final static Scanner scanner = new Scanner(System.in);
    private static final Librarian librarian = new Librarian(library);
    public static void main(String[] args) {
        System.out.println("Выберите действие:" +"\n1-Вывести каталог"+
                "\n2-Добавить объект"+"\n3-Выдать объект"+
                "\n4-Вернуть объект" +"\n5-Выход");
        boolean running = true;
        while(running){
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> librarian.getAll();
                    case 2 -> {
                        librarian.setData();
                        Book book = librarian.get();
                        if(!librarian.contains(book)){
                            librarian.add(book);
                        }
                        else{
                            librarian.updateCopies(book);
                        }
                    }
                    case 3 -> {
                        System.out.println("Введите название книги для выдачи: ");
                        String titleToTake = scanner.nextLine();
                        librarian.take(titleToTake);
                    }
                    case 4 -> {
                        System.out.println("Введите название книги для возврата: ");
                        String titleToReturn = scanner.nextLine();
                        librarian.returnBook(titleToReturn);
                    }
                    case 5 -> {
                        System.out.println("Выход");
                        running = false;
                    }
                    default-> throw new NumberFormatException("Вы ввели несуществующий пункт меню");
                }
            }
            catch(NullPointerException ex){
                System.out.println("Не определено значение выбора!");
            } catch (NoAvailableCopiesException e) {
                System.out.println(e.getMessage());
            } catch (ItemNotFoundException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
