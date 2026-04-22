package com.sk.searches;

import com.sk.arrays.DynamicArray;

public class LinearSearch implements Search{
    @Override
    public int searchAndReturn(DynamicArray arr,int key) {
        for(int i=0;i<arr.size();i++){
            if(arr.get(i) == key) {
                return arr.get(i);
            }
        }

        return -1;
    }
}
