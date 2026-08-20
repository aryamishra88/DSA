package Queues;
import java.util.*;

public class QueueUsingDeque {
    static class Queue{
        Deque<Integer> q=new ArrayDeque<>();
        public void enqueue(int data){
        q.addLast(data);
        }
        public int dequeue(){
            return q.removeFirst();
        }
        public int peek(){
            return q.getFirst();
        }
    }
    public static void main(String args[]){
        Queue q=new Queue();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
    }  
}

    

