package library.exceptions;

public class NoAvailableCopiesException extends Exception{
    public NoAvailableCopiesException(){
        super();
    }
    public NoAvailableCopiesException(String message){
        super(message);
    }
    public NoAvailableCopiesException(String message,Throwable e){
        super(message);
    }
}
