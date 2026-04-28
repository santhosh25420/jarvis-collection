package com.sk.jarvis.queue;

public class LinkedListQueue<T> implements IQueue<T> {

    private Node<T> lead;
    private int size;

    public LinkedListQueue(){

    }

    public LinkedListQueue(T data){
        Node<T> newNode = newNode(data);
        if(this.lead == null){
            this.lead = newNode;
        }else{
            this.lead.setNext(newNode);
        }
        this.size++;
    }

    @Override
    public void enqueue(T data) {
        Node<T> newNode = newNode(data);
        if(this.lead == null){
            this.lead = newNode;
        }else{
            Node<T> temp = this.lead;
            while(temp.getNext()!=null){
                temp = temp.getNext();
            }
            temp.setNext(newNode);
        }
        this.size++;
    }

    @Override
    public T dequeue() {
        Node<T> temp = this.lead;
        this.lead = temp.getNext();
        temp.setNext(null);
        this.size--;
        return temp.getData();
    }

    @Override
    public int size() {
        return this.size;
    }

    private Node<T> newNode(T data){
        return new Node<>(data);
    }

    private static class Node<T>{

        T data;
        Node<T> next;

        public Node(){

        }

        public Node(T data){
            this.data = data;
        }

        public T getData() {
            return data;
        }

        public void setData(T data) {
            this.data = data;
        }

        public Node<T> getNext() {
            return next;
        }

        public void setNext(Node<T> next) {
            this.next = next;
        }
    }
}
