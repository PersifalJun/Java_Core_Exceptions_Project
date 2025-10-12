package library.service;
import library.exceptions.ItemNotFoundException;
import library.exceptions.NoAvailableCopiesException;
import library.model.Book;
import library.repository.Library;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class Librarian {
    private final Library library;

    public void getAll() throws ItemNotFoundException {
        library.getAllBooks();
    }
    public void add(Book book) {
        library.addBook(book);
    }
    public void take(String title) throws NoAvailableCopiesException, ItemNotFoundException {library.takeBook(title);}

    public void returnBook(String title) throws ItemNotFoundException {
        library.returnBook(title);
    }
    public boolean contains(Book book){
        return library.containsBook(book);
    }
    public void setData(){
        library.setBookData();
    }
    public void updateCopies(Book book){
        library.updateBookCopies(book);
    }
    public Book get(){
        return library.getBook();
    }
}
