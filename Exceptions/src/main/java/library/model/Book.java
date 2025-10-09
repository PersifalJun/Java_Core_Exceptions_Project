package library.model;
import lombok.*;

@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(of = {"title", "author"})
public class Book {
    private String title;
    private String author;
    private int availableCopies;
    @Override
    public String toString(){
        return "Book: " + "\n title: " + title + "\n author: " + author + "\n availableCopies: " + availableCopies +"\n";
    }
}
