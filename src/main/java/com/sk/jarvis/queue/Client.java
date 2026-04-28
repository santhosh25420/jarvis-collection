package com.sk.jarvis.queue;

public class Client {

    public static void main(String[] args){
        IQueue<Integer> queue = new LinkedListQueue<>(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);

        System.out.println(queue.dequeue());
        int size = queue.size();
        for(int i=0;i<size;i++){
            System.out.println(queue.dequeue());
        }
    }
}
