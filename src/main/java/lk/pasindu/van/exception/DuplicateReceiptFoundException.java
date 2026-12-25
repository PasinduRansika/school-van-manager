package lk.pasindu.van.exception;

public class DuplicateReceiptFoundException extends RuntimeException{
    public DuplicateReceiptFoundException(String message){
        super(message);
    }
}
