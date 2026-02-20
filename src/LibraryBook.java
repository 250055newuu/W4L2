public class LibraryBook {
    private String bookTitle = "Unknown";
    private String author = "Unknown";
    private int pages = 1;

    public void setPages(int pages){
        if (pages > 0) {
            this.pages = pages;
        }
        else {
            this.pages = 0;
        }
    }
    public int getPages() { return pages; }

    public void setAuthor(String author){
        this.author = author;
    }
    public String getAuthor() { return author; }

    public void setBookTitle(String bookTitle){
        this.bookTitle = bookTitle;
    }
    public String getBookTitle() { return bookTitle; }

    public boolean isThick(int pages){
        if (pages > 500){
            return true;
        }
        else {
            return false;
        }
    }

}
