package Day08.Thread;

class CustomRunnable implements Runnable {
    @Override
    public void run() {
        synchronized (this){
        for (int i = 0; i <5; i++) {
            System.out.println(Thread.currentThread().getName() + " " + i);
        }
    }
}

public static void main(String[] args) {
        Runnable runnable=new CustomRunnable();
        Thread t1=new Thread(runnable,"mythread");
        Thread t2=new Thread(runnable,"mythread");
        t1.run();
        t2.run();
}
}
