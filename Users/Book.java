package Users;

public class Book {
    //atributos
    private String name;
    private boolean available;

    //constuctor
    /**
     * @param name
     * @param available
     */
    public Book(String name, boolean available){
        this.name = name;
        this.available = available;
    }//end Book
    public Book(String name){
        this.name = name;
        this.available = true;
    }//end Book
    //metodo showUser
    public String ShowBookInfo(){
        if (available) {
            return "The book '" + name + " is available.";
        }else{
            return "The book '" + name + "' is checkedout.";
        }//end if else
    }//ends ShowBookInfo
    
    /**
     * get y set
     * @param name
     */
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    /**
     * @param available
     */
    public boolean getAvailable(){
        return available;
    }
    public void setavailable(boolean available){
        this.available = available;
    }
}//ends public class Book

