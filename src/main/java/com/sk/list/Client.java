package com.sk.list;

public class Client {

    public static void main(String [] args){

        IList<Integer> integerIList = new LinkedList<>(1);
        integerIList.prepend(2);
        integerIList.prepend(3);
//        integerIList.delete();
       // integerIList.delete();

        integerIList.append(4);
        integerIList.append(5);
       //integerIList.delete();
        integerIList.append(6);
        //integerIList.remove();
        integerIList.forEach(System.out::println);


    }
}
