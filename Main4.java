import java.util.*;
public class Main4{
    public final int max=4;
    public int[]arr=new int [max];
    public int R=-1;
    public int F=-1;
   
public void enqueue(int data){
    if (R== max-1){
        System.out.println("overflow");
        return;
       
    }
    R++;
    arr[R]=data;
       System.out.println("Enqueue Data:"+data);
       
}
public void dequeue(){
    if (F==-1&&R==-1){
        System.out.println("underflow");
        return;
       
    }
    if (F>=R){
  System.out.println("underflow");
  return;
    }
         F++;
        int deletedata=arr[F];
     System.out.println("Dequeue data :"+deletedata);
   
     System.out.println("array:");
       for (int i=F;i<R;i++){
             System.out.print("["+arr[i]+"]");
       } System.out.println("");
}  
public static void main(String []args){
    Main4 Q= new Main4();
    Q.enqueue(10);
    Q.enqueue(20);
Q.enqueue(30);
    Q.enqueue(40);

     Q.dequeue();
    Q.dequeue();
    
   
    

}}
