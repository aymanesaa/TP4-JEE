package net.codeJava;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "book")
@NamedNativeQueries({
        @NamedNativeQuery(
                name = "Book.insertBook",
                query = "INSERT INTO book (title, auteur, price) " +
                        "VALUES ('1984', 'George Orwell', 100)"
        )
})
@NamedQueries({
        @NamedQuery(
                name = "Book.updatePrix",
                query = "UPDATE Book b SET b.price = b.price * 1.05 WHERE b.price > 50"
        )
})
public class Book {
    private Integer bookId;
    private String title;
    private String author;
    private float price;

    @Id
    @Column(name = "book_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    @Column(name = "title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "auteur")
    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Column(name = "price")
    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }
}