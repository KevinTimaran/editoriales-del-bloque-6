package Ejercicio5;

public class Book extends Publication {
    private int pageCount;
    private int publicationYear;

    public Book() {
        super();
        this.pageCount = 0;
        this.publicationYear = 0;
    }

    public Book(int pageCount, int publicationYear) {
        this.pageCount = pageCount;
        this.publicationYear = publicationYear;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return "Book [title=" + getTitle() +
               ", price=" + getPrice() +
               ", pageCount=" + pageCount +
               ", publicationYear=" + publicationYear + "]";
    }
}
