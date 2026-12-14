package Solution.Clq_Questions.Clg;
// By extending Thread class
public class Createthread extends Thread{
          public void run(){
              System.out.println("My thread is running");
          }

    public static void main(String[] args) {
              Createthread ct = new Createthread();

              ct.start();

    }
}
