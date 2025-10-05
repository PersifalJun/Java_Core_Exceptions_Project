package library.repository;

import library.exceptions.ItemNotFoundException;
import library.exceptions.NoAvailableCopiesException;
import library.model.Book;

import java.util.*;

import static java.util.Objects.nonNull;


public class Library {
    private  List<Book> books = new ArrayList<>();
    private ListIterator<Book> listIterator;



    public void getAllBooks() throws ItemNotFoundException {

            if(books.isEmpty()){
                throw new ItemNotFoundException("В библиотеке нет книг!");
            }
            listIterator = books.listIterator();
            System.out.println("Все книги: ");
            while(listIterator.hasNext()) {
                System.out.println(listIterator.next());
                System.out.println("-".repeat(50));


            }


    }

    public boolean containsBook(Book book){

        return books.contains(book);

    }

    public void addBook(String title,String author,int copies){

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setAvailableCopies(copies);

        if(!containsBook(book)){
            books.add(book);
            System.out.println("Добавлена новая книга: " + book);
        }
        else{
            listIterator = books.listIterator();
            while(listIterator.hasNext()){
                Book sameBook =  listIterator.next();
                if(sameBook.equals(book)){
                    sameBook.setAvailableCopies(book.getAvailableCopies()+sameBook.getAvailableCopies());
                    System.out.println("Кол-во книг обновлено: " + sameBook.getTitle() + " - " + sameBook.getAvailableCopies() + " штук(и)");
                    break;
                }
            }
        }
    }

    public void takeBook(String title) throws NoAvailableCopiesException, ItemNotFoundException {

        listIterator = books.listIterator();
        while (listIterator.hasNext()) {
            Book book = listIterator.next();
            if (nonNull(book.getTitle()) && book.getTitle().equalsIgnoreCase(title) && book.getAvailableCopies()!=0) {
                if (book.getAvailableCopies() <= 0) {
                    listIterator.remove();
                    throw new NoAvailableCopiesException("Нет ни одной копии данной книги!");
                }
                book.setAvailableCopies(book.getAvailableCopies() - 1);
                System.out.println("Выдана книга: " + book.getTitle() + ". Осталось: " + book.getAvailableCopies());
                return;
            }
        }
        throw new ItemNotFoundException("Таких книг нет в ассортименте!");
    }

        public void returnBook(String title) throws ItemNotFoundException{

            listIterator = books.listIterator();
            while (listIterator.hasNext()) {
                Book book = listIterator.next();
                if (nonNull(book.getTitle()) && book.getTitle().equalsIgnoreCase(title) && book.getAvailableCopies()!=0) {
                    book.setAvailableCopies(book.getAvailableCopies() + 1);
                    System.out.println("Возвращена книга: " + book.getTitle() + ". Осталось: " + book.getAvailableCopies());
                    return;
                }
            }
            throw new ItemNotFoundException("Таких книг больше нет в ассортименте,поэтому нельзя вернуть!");
        }





}
