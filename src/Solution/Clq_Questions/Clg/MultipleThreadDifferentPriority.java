package Solution.Clq_Questions.Clg;

public class MultipleThreadDifferentPriority extends  Thread {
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

        MultipleThreadDifferentPriority obj1 = new MultipleThreadDifferentPriority();
        MultipleThreadDifferentPriority obj2 = new MultipleThreadDifferentPriority();
        MultipleThreadDifferentPriority obj3 = new MultipleThreadDifferentPriority();


        obj1.setName("Thread1");
        obj2.setName("Thread2");
        obj3.setName("Thread3");


        obj1.setPriority(5);
        obj2.setPriority(3);
        obj3.setPriority(2);


    obj1.start();
    obj2.start();
    obj3.start();


    }
}
