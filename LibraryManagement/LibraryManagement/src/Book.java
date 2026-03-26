public class Book {
    private int id;
    private String title;
    private String author;
    private String genre;
    private int copies;

    // Constructor with id
    public Book(int id, String title, String author, String genre, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.copies = copies;
    }

    // Constructor without id (for new books)
    public Book(String title, String author, String genre, int copies) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.copies = copies;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getCopies() { return copies; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setCopies(int copies) { this.copies = copies; }
}