public class Book {

    private String title;
    private int releaseYear;
    private Author author;
    private int pages;

    public Book(String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;

    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public boolean isBig() {
        if (pages > 500) {
            return true;

        } else
            return false;
    }

    public boolean matches(String word) {

        if (title.contains(word) || author.getName().contains(word) || author.getSurname().contains(word)) {
            return true;

        } else

            return false;

    }

    public int estimatePrice() {
        int result;
        int sum = (int) (Math.floor((pages * 3) * Math.sqrt(author.getRating())));

        result = Math.max(sum, 250);
        return result;
    }
}
