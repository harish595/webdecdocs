// class Demo
// {
//    {
//      System.out.println("Hello World");
//    }
// }

// Error: Main method not found in class Demo, please define the main method as:
//    public static void main(String[] args)
// or a JavaFX application class must extend javafx.application.Application


class Demo
{

    class Test{
        int a =10;
       
    }
    public static void main(String[] args) {
        System.out.println("Hello World");
        Test t1 = new Demo().new Test();
        System.out.println(t1.a);
        
    }
    
}