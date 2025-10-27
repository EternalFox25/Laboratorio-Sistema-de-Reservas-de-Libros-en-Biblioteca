package Users;

public abstract class LibraryUser {
    //atributos
    private String name;

    //constuctor 
    /**
     * @param name
     */
    public LibraryUser(String name){
        this.name = name;
    }//end LibraryUser
    //metodo showUser
    public String ShowUser(){
        return "User: " + name;
    }//ends ShowUser
    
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
}//ends public class LibraryUser
