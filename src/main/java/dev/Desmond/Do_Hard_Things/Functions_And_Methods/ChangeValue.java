package dev.Desmond.Do_Hard_Things.Functions_And_Methods;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ChangeValue{
    public static void main(String[] args){
     int[] arr = {5, 4, 6, 7, 9};
     change(arr);
     System.out.println(Arrays.toString(arr));
    }

    static void change(int[] nums){
        nums[0] = 99;
    }
}