package co.istad.exception;

//create exception class
public class ScoreFormatException extends Exception{

    // Activate exception
    public ScoreFormatException(){
        super(); //important
    }
    public ScoreFormatException(String message){
        super(message);
    }
}
