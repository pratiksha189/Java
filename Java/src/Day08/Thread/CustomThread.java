package Day08.Thread;

public class CustomThread extends Thread{
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName());
        Thread t1 = new Thread();
        t1.setName("MyThread");
        t1.run();
        t1.start();


    }
}
