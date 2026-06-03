

class Task implements Runnable{

    private String message;
    public Task(String message){
     this.message = message;
    }
    @Override
    public void run(){

        for(int i=1;i<=5;i++){
           System.out.println(message+"-"+i);
           try{
             Thread.sleep(500);
           }
           catch(InterruptedException e){
            System.out.print(e.getMessage());
           }
        }

    }

}
public class ThreadDemo{
    public static void main(String[] args){

        Task t1 = new Task("Hello");
        Task t2 = new Task("Bye");
        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);
        thread1.start();
        thread2.start();

    }
}