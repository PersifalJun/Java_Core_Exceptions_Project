package library.repository;

import library.exceptions.ItemNotFoundException;
import library.exceptions.NoAvailableCopiesException;
import library.model.Book;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import static java.util.Objects.nonNull;

@Getter
public class Library {
    private List<Book> books = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private Iterator<Book> listIterator;
    private Book book;

    public List<Book> getAllBooks() throws ItemNotFoundException {
            if(books.isEmpty()){
                throw new ItemNotFoundException("В библиотеке нет книг!");
            }
            System.out.println("Все книги: " + books);
            return books;
        }
    public boolean containsBook(Book book){return books.contains(book);}

    public void setBookData(){
        System.out.println("Введите название книги для пополнения библиотеки ассортиментом: ");
        String title = scanner.nextLine();
        System.out.println("Введите автора книги: ");
        String author = scanner.nextLine();
        System.out.println("Введите количество копий книги: ");
        Integer copies = null;
        try{
            copies = Integer.parseInt(scanner.nextLine());
        }catch(NullPointerException ex){
            ex.printStackTrace();
        }
        if(!title.isEmpty() && !author.isEmpty()) {
            book = Book.builder()
                    .title(title)
                    .author(author)
                    .availableCopies(copies)
                    .build();
        }
        else{
            throw new IllegalStateException("Название книги и автор не могут быть пустыми!");
        }
    }
    public void updateBookCopies(Book book){
        listIterator = books.iterator();
        while(listIterator.hasNext()){
            Book sameBook =  listIterator.next();
            if(sameBook.equals(book)){
                sameBook.setAvailableCopies(book.getAvailableCopies()+sameBook.getAvailableCopies());
                System.out.println("Кол-во книг обновлено: " + sameBook.getTitle() + " - " + sameBook.getAvailableCopies());
                break;
            }
        }
    }
    public void addBook(Book book){
            if(nonNull(book)){
                books.add(book);
                System.out.println("Добавлена новая книга: " + book);
            }
            else{
                throw new NullPointerException("Новая книга не создана,так как поля объекта null");
            }
    }
    public void takeBook(String title) throws NoAvailableCopiesException, ItemNotFoundException {
        for(Book book : books){
            if (nonNull(book.getTitle()) && book.getTitle().equalsIgnoreCase(title)) {
                if (book.getAvailableCopies() == 0) {
                    throw new NoAvailableCopiesException("Нет ни одной копии данной книги!");
                }
                book.setAvailableCopies(book.getAvailableCopies() - 1);
                System.out.println("Выдана книга: " + book.getTitle() + ". Осталось: " + book.getAvailableCopies());
                return;
            }
        }
        throw new ItemNotFoundException("Таких книг нет в каталоге!");
    }
        public void returnBook(String title) throws ItemNotFoundException{
            for(Book book : books){
                if (nonNull(book.getTitle()) && book.getTitle().equalsIgnoreCase(title)) {
                    book.setAvailableCopies(book.getAvailableCopies() + 1);
                    System.out.println("Возвращена книга: " + book.getTitle() + ". Осталось: " + book.getAvailableCopies());
                    return;
                }
            }
            throw new ItemNotFoundException("Таких книг не было или больше нет в ассортименте,поэтому нельзя вернуть!");
        }
}
