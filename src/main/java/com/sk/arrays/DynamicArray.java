package com.sk.arrays;

public class DynamicArray {

    private int capacity =10;
    private int[] arr = new int[capacity];
    private int size =0;

    public DynamicArray(){

    }

    public DynamicArray(int capacity){
        this.arr = new int[capacity];
    }

    public void add (int element){
        if(size == capacity){
            resize();
        }
        arr[size] = element;
        this.size++;
    }

    public int get(int index){
        for(int i=0;i<size;i++){
            if(i==index){
                return arr[i];
            }
        }
        return -1;
    }

    public int size(){
        return this.size;
    }

    private void resize(){
        this.capacity = this.capacity*2;
        int[] newArr = new int[this.capacity];
        for(int i=0;i<size;i++){
            newArr[i] = arr[i];
        }
        arr = newArr;
    }


}
