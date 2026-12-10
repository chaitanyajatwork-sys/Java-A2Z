public class wrapper {
    public static void main(String[] args) {
        String a="100";
        String b="200";

        //primitive to wrapper

        int num1=Integer.parseInt(a);
        int num2=Integer.parseInt(b);
        //Autoboxing
        Integer obj1=num1;
        Integer obj2=num2;
        //Unboxing
        int x=obj1;
        int y=obj2;

        int sum=x+y;
        System.out.println("First integer="+x);
        System.out.println("Secnd intger="+y);

        System.out.println("Autoboxed values="+obj1+" "+obj2);
        System.out.println(sum);
    }

    
}
