package Day08.Thread;

public class CustomThread1 extends Thread{
        @Override
        public void run(){
            for( int i=0; i<9;i++) {
                System.out.println(Thread.currentThread().getName() + " " + i);
            }
        }

        public static void main(String[] args) throws InterruptedException {
            System.out.println(Thread.currentThread().getName());
            Thread t1=new CustomThread1();
            t1.setName("---------MY THREAD--------------");

            System.out.println(Thread.currentThread().getName());
            t1.start();

            Thread.sleep(12);
            System.out.println(Thread.currentThread().getName());
        }
    }


