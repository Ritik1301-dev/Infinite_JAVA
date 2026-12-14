package Solution.Clq_Questions.Clg;


class Hi{
    public void show(){
       for (int i=0;i<=5;i++){
           System.out.println("Hi");
           try{
               Thread.sleep(500);
           }
           catch (Exception e){
               System.out.println("exception catched");
           }
       }
    }
}

class Hello{
    public void show(){
        for (int i=0;i<=5;i++){
            System.out.println("Hello");
            try{
                Thread.sleep(500);
            }
            catch (Exception e){
                System.out.println("exception catched");
            }
        }
    }
}

public class ThreadClass {

    public static void main(String[] args) {
        Hi hi = new Hi();
        Hello hello = new Hello();
        hi.show();
        hello.show();
    }
}

