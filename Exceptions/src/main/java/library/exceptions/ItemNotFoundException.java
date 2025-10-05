package library.exceptions;

public class ItemNotFoundException extends Exception {

    public ItemNotFoundException(){
        super();
    }
    public ItemNotFoundException(String message){
        super(message);
    }
    public ItemNotFoundException(String message,Throwable e){
        super(message);
    }
}
