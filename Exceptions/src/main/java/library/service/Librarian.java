package library.service;


import library.repository.Library;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;

@AllArgsConstructor
public class Librarian {
    private final Library library;

    @SneakyThrows
    public void getAll() {
        library.getAllBooks();
    }

    public void add(String title,String author,int copies){
        library.addBook(title,author,copies);
    }
    @SneakyThrows
    public void take(String title){
        library.takeBook(title);
    }

    @SneakyThrows
    public void returnBook(String title){
        library.returnBook(title);
    }


}
