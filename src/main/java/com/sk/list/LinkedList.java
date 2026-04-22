package com.sk.list;

import java.util.Iterator;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public class LinkedList<T> implements IList<T>{

    private Node<T> head;
    private int size;

    private static final Logger LOGGER = Logger.getLogger(LinkedList.class.toString());

    public LinkedList(){

    }

    public LinkedList(T data){
        prepend(data);
    }


    @Override
    public boolean prepend(T data) {
       try{
           Node<T> newElement = newNode(data);
           if(this.head == null){
               this.head = newElement;
           }else{
               Node<T> temp = this.head;
               newElement.setNext(temp);
               this.head = newElement;
           }
           this.size++;
           return true;
       }catch(Exception e){
           e.printStackTrace();
           return false;
       }

    }

    @Override
    public boolean append(T data) {
        Node<T> temp = this.head;
        Node<T> newNode = newNode(data);
        //iterate until the last element

        while(temp.getNext()!= null){
            temp = temp.getNext();
        }
        temp.setNext(newNode);
        this.size++;
        return true;
    }

    @Override
    public void delete() {
        Node<T> temp = this.head.getNext();
        this.head.setNext(null);
        this.head = temp;
        this.size --;
    }

    @Override
    public void remove() {
        //iterate until the second last element

        Node<T> temp = this.head;
        while(temp.getNext().getNext()!= null){
            temp = temp.getNext();
        }
        temp.setNext(null);
        this.size--;
    }

    /*
    *  the following three except reverse() methods is not rooted to linkedlist since
    * they are very costly to implement with the LinkedList data structure as the LL is not structured such a way
    * the insertion and deletion at a certain position will cost more in case of Linked list as the
    * position decides the no of traversal need to make to get to an element and the other reference accordingly is a separate
    * execution so we are skipping it as of now
     */

    @Override
    public boolean insert(int pos, T data) {
        return false;
    }

    @Override
    public void remove(int pos) {

    }

    @Override
    public Optional<T> find(T data) {
        return Optional.empty();
    }

    @Override
    public void reverse() {

    }

    @Override
    public int size() {
        return this.size;
    }

    private Node<T> newNode(T data){
        return new Node<T>(data);
    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator();
    }


    private  class LinkedListIterator implements Iterator<T>{

        Node<T> temp =  head;

        @Override
        public boolean hasNext() {
            return temp!=null;
        }

        @Override
        public T next() {
            Node<T> res = temp;
            temp = temp.getNext();
            return res.data;
        }
    }

    private static class Node<T>{
        private T data;
        private Node<T> next;

        public Node() {
        }

        public Node(T data) {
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
