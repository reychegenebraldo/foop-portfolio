public class LibraryBook {
    private String title;
    private String author;
    private int copies;
    private int borrowed;
    
    public LibraryBook(String title, String author, int copies) {
        this.title = title;
        this.author = author;
        this.copies = copies;
        this.borrowed = 0;
    }
    
    public String getTitle() {
        return title;
    }
    
    public int getAvailable() {
        return copies - borrowed;
    }
    
    public boolean borrow() {
        if (getAvailable() == 0) {
            return false;
        } else {
            borrowed++;
            return true;
        }
    }
    
    public boolean returnBook() {
        if (borrowed == 0) {
            return false;
        } else {
            borrowed--;
            return true;
        }
    }
    
    public void showInfo() {
        System.out.println(title + " by " + author + ": " + getAvailable() + " of " + copies + " available");
    }
}