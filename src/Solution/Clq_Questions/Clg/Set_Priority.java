package Solution.Clq_Questions.Clg;

public class Set_Priority  extends  Thread{
    public void run(){
        try{
            System.out.println("Name = " + this.getName());
            System.out.println("Priority = " + this.getPriority());
        }
        catch (Exception e){
            System.out.println("Exception occured");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main Thread Name = " + Thread.currentThread().getName());
        Set_Priority obj = new Set_Priority();
         obj.setPriority(1);
        obj.start();
    }
}
