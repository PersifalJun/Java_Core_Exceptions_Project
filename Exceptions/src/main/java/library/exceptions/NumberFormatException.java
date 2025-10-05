package library.exceptions;

public class NumberFormatException extends Exception{

    public NumberFormatException(){
        super();
    }
    public NumberFormatException(String message){
        super(message);
    }
    public NumberFormatException(String message,Throwable ex){
        super(message);
    }
}
