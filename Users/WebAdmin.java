package Users;

public class WebAdmin extends LibraryUser implements BookReserver, AvailabilityManager {

    public WebAdmin(String name) {
        super(name);
    }

    public void modifyAvailability(String title, boolean available){
        if (available){
            System.err.println(super.getName() + "(admin) set the book '" + title + "' as available");
        }else{
           System.err.println(super.getName() + "(admin) set the book '" + title + "' as unavailable");
        }//end if
    }
    
    public void reserveBook(String title){
        System.err.println(super.getName() + "(admin) has reserved the book: " + title);
    }
}