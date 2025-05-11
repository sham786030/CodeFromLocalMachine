
public class EvenOddPrintInThread {

    public static void main(String[] args) {
        Runnable r = new Runnable1();
        Thread t = new Thread(r);
        Runnable r2 = new Runnable2();
        Thread t2 = new Thread(r2);
        t.start();
        t2.start();
    }
}

//Method to generate even number
class Runnable2 implements Runnable{
    public void run(){
        for(int i=0;i<11;i+=2) {
            System.out.println("from runnable2: "+i);
        }
    }
}
//Method to generate odd number
class Runnable1 implements Runnable{
    public void run(){
        for(int i=1;i<=11;i+=2) {
           System.out.println("from runnable1: "+i);
        }
    }
}

/*Output
 * from runnable1: 1
from runnable1: 3
from runnable1: 5
from runnable1: 7
from runnable1: 9
from runnable1: 11
from runnable2: 0
from runnable2: 2
from runnable2: 4
from runnable2: 6
from runnable2: 8
from runnable2: 10

 * */






