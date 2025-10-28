package Users;

public class Reader extends LibraryUser implements BookReserver {
    private Book booksTaken;

    public Reader(String name, Book booksTaken) {
        super(name);
        this.booksTaken = booksTaken;
    }

   /**
     * get y set
     * @param booksTaken
     */
    public Book getBooksTaken(){
        return booksTaken;
    }
    public void setBooksTaken(Book booksTaken){
        this.booksTaken = booksTaken;
    }
    public void reserveBook(String title){
        System.err.println(super.getName() + " has checked out the book: " + title + ".");
    }
    
}// end Reader