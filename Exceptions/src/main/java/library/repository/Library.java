package library.repository;

import library.exceptions.ItemNotFoundException;
import library.exceptions.NoAvailableCopiesException;
import library.model.Book;

import java.util.*;


public class Library {
    private  List<Book> books = new ArrayList<>();
    private ListIterator listIterator;



    public void getAllBooks() throws ItemNotFoundException{
        try{
            listIterator = books.listIterator();
            System.out.println("Все книги: ");
            while(listIterator.hasNext()){
                System.out.println(listIterator.next());
                System.out.println("-".repeat(50));
            }

        }
        catch(NoSuchElementException ex){
            throw new ItemNotFoundException("В библиотеке нет книг!",ex);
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
            System.out.println("Добавлена новая книга: " + book + " в количестве: " + book.getAvailableCopies());
        }
        else{
            listIterator = books.listIterator();
            while(listIterator.hasNext()){
                Book sameBook = (Book) listIterator.next();
                if(sameBook.equals(book)){
                    book.setAvailableCopies(book.getAvailableCopies()+sameBook.getAvailableCopies());
                }
            }
            System.out.println("Увеличено кол-во книг c названием: " + book.getTitle() + ", автором: " + book.getAuthor()+ " на " + book.getAvailableCopies() + "штук");


        }

    }

     public void takeBook(String title) throws NoAvailableCopiesException, ItemNotFoundException {

        try{
            listIterator  = books.listIterator();
            while(listIterator.hasNext()){
                Book book = (Book) listIterator.next();
                if(book.getTitle().equals(title)){
                    book.setAvailableCopies(book.getAvailableCopies()-1);

                }

            }
        }
        catch(NoSuchElementException ex){
            throw new ItemNotFoundException("Таких книг нет в ассортименте!",ex);
        }
        catch(Exception ex){
            throw new NoAvailableCopiesException("Нет ни одной копии данной книги!",ex);
        }

     }

        public void returnBook(String title) throws ItemNotFoundException{
            try{
                listIterator  = books.listIterator();
                while(listIterator.hasNext()){
                    Book book = (Book) listIterator.next();
                    if(book.getTitle().equals(title)){
                        book.setAvailableCopies(book.getAvailableCopies()+1);

                    }

                }
            }
            catch(NoSuchElementException ex){
                throw new ItemNotFoundException("Таких книг нет в ассортименте!",ex);
            }


        }




}
