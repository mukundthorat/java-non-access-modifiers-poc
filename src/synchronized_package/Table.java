package synchronized_package;
//shared resource
public class Table {

    public synchronized void printTable(int number){
        for(int i=1;i<=3;i++){
            System.out.println(
                    Thread.currentThread().getName()+" : "+(number*i)
            );

            try{
                Thread.sleep(200);

            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
