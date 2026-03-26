package Day08.Thread;

import java.beans.IntrospectionException;
import java.sql.SQLOutput;

class CustomRunnable1 extends Thread{
    @Override
    public void run(){
        for( int i=0; i<5;i++) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println(Thread.currentThread().getName());
        Thread t1=new Thread();
        t1.setName("---------MY THREAD--------------");
        System.out.println(t1.getName());
        System.out.println(Thread.currentThread().getName());
        t1.start();
        Thread.sleep(10);
        System.out.println(Thread.currentThread().getName());
    }
}
