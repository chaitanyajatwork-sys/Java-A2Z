import java.util.*;
public class areaoverloadmethod {

    int area(int a){
        return a*a;
    }

    int area(int a,int b){
        return a*b;
    }

    public static void main(String[]args){

        areaoverloadmethod obj=new areaoverloadmethod();
        System.out.println(obj.area(22));
        System.out.println(obj.area(2,4));

    }

    
}
