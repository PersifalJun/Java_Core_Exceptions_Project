package library.model;

import lombok.*;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private  String title;
    private  String author;
    private  int availableCopies;


    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (isNull(obj) || this.getClass() != obj.getClass()) return false;

        Book bookObj = (Book) obj;


        if (!(this.author.equals(bookObj.author))) return false;

        return (nonNull(this.title) ? this.title.equals(bookObj.title) : bookObj.title == null);

    }

    @Override
    public int hashCode() {
        int result = title != null ? title.hashCode() : 0;
        result = 31 * result + (nonNull(author) ? author.hashCode() : 0 );
        return result;

    }
    @Override
    public String toString(){
        return "Book: " + "\n title: " + title + "\n author: " + author + "\n availableCopies: " + availableCopies;
    }

}
