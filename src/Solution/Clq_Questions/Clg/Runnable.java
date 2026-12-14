package Solution.Clq_Questions.Clg;

import Solution.Area.Main;
// By implementing Runnable interface
public class Runnable {

    public void run(){
        System.out.println("My thread is in running state");
    }

    public static void main(String[] args) {
         Createthread  obj = new Createthread();
         Thread tobj = new Thread(obj);
         tobj.start();
    }
}
