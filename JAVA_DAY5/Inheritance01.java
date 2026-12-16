class Person{
    String name;
    String display(){
        return name;
    }
}

class Student extends Person{

    
}
public class Inheritance01 {
    public static void main(String[] args){
        Student sdt = new Student();
        System.out.println(sdt.display());
    }
}