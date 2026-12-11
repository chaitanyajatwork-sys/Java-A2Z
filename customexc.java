import java.util.*;
class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
        super(message);
    }
}


public class customexc {

    static void checkMarks(int marks) throws InvalidMarksException{
        if(marks<0||marks>100){
            throw new InvalidMarksException("Marks not in range");
        }else{
            System.out.println("Valid range");
        }
    }




    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int marks;
        System.out.println("Enter marks");
        marks=in.nextInt();

        try{
            checkMarks(marks);
        }
        catch(InvalidMarksException e){
            System.out.println("Exception="+e.getMessage());
        }
        finally{
            System.out.println("executed");
        }
    }
    
}
