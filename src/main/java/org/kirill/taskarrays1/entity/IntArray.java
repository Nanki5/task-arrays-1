package org.kirill.taskarrays1.entity;

import org.kirill.taskarrays1.exception.ArrayException;

import java.util.Arrays;

public class IntArray {
    private int[] values;

    public IntArray(int[] values){
        if(values == null){
            this.values = new int[0];
        }else {
            this.values = Arrays.copyOf(values,values.length);
        }
    }

    public int getSize(){
        return values.length;
    }

    public int getValue(int index) throws ArrayException {
        if(index < 0 || index >= values.length){
            throw new ArrayException("Invalid index of array : " + index);
        }
        return values[index];
    }

    public void setValue(int index, int value) throws ArrayException {
        if(index < 0 || index >= values.length){
            throw new ArrayException("Invalid index of array : " + index);
        }
        values[index] = value;
    }

    public int[] getValues(){
        return Arrays.copyOf(values,values.length);
    }
}
