public class Student {
    String name;
    int roll;
    int section;
    double CGPA;
    
    Student(String name,int roll,int section,double CGPA){

        this.name=name;
        this.roll=roll;
        this.section=section;
        this.CGPA=CGPA;

    }

    void Display(){
        System.out.println("Name="+name);
        System.out.println("RollNo"+roll);
        System.out.println("Section"+section);
        System.out.println("CGPA"+CGPA);
    }

    public static void main(String[] args) {
        Student obj=new Student("Rohit",25,8,8.2);
        obj.Display();
    }
}
