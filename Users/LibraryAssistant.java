package Users;

public class LibraryAssistant extends LibraryUser implements AvailabilityManager{
        
    public LibraryAssistant(String name) {
        super(name);
    }

    public void modifyAvailability(String title, boolean available){
        if (available){
            System.err.println("The book '" + title + "' is now available");
        }else{
            System.err.println("The book '" + title + "' is now checked out");
        }//end if
    }//end modifyAvailability
}//end LibraryAssistant