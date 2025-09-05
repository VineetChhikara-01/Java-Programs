
public class polymorphism {
    String name;
    int age;

    public void student(String name){
        System.out.println(this.name);
    }
    public void student(int age){
        System.out.println(age);
    }
    public void student(String name,int age){
        System.out.println(name+" "+age);
    }


    public static void main(String[] args){
        polymorphism s1= new polymorphism();
        s1.name="vineet";
        s1.age=20;
        s1.student(s1.name);
        s1.student(s1.name,s1.age);
        s1.student(s1.age);
    }
}