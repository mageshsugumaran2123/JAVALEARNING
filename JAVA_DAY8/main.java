class a{
    void display(){
        System.out.println("In A");
    }
}
class b{
    void display(){
        System.out.println("In B");
    }
}
class main{
    public static void main(String args[]){
        a obj1 = new b();
        obj1.display();
    }
}