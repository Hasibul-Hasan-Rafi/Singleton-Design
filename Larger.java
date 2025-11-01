
public class Larger{
    private static Larger instance;
    private Larger(){}

public static Larger getInstance(){
    if(instance == null)  
    instance = new Larger();
    return instance;
}
public void log(String message){
System.out.println("LOG " +message);
}
    public static void main(String []args){
    Larger larger1 = Larger.getInstance();
    Larger larger2 = Larger.getInstance();
    larger1.log("Application started");
    larger2.log("Database connected");
    System.out.println(larger1==larger2);
    }
}

