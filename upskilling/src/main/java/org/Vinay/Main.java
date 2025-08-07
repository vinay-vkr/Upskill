package org.Vinay;

import com.sun.source.tree.Tree;

import java.util.*;


public class Main {
    public static void main(String[] args) {
        //List<Integer> nums= Arrays.asList(7,8,9,9);
        //List<Integer> nums= new ArrayList<Integer>();
       // Set<Integer> nums= new HashSet<Integer>();
        //Collection<Integer> nums= new ArrayList<Integer>(); //here we are using Collection which is an interface.
        Set<Integer> nums= new TreeSet<Integer>(); //TreeSet will follow the sorted values that means it will show the integers as in ascending order in output console.
        nums.add(72);
        nums.add(21);
        nums.add(16);
        nums.add(2); //set will not accept repeated value  but List will accept repeated values.
        for(int n: nums){
            System.out.println(n);
        }

    }
}