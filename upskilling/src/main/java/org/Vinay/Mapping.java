package org.Vinay;

import java.util.HashMap;
import java.util.Map;



public class Mapping {
    public static void main(String[] args){

        Map<String, Integer> data= new HashMap<>();

        data.put("Vinay",24);
        data.put("Kumar", 23);
        data.put("Chandu",24);
        data.put("Rapolu", 23);

//        System.out.println(data.get("rap")); //It will write null value because we didn't create the data for rap
//        System.out.println(data.getOrDefault("rap",3));//It will write the value which is in Int
//
//        System.out.println(data);
        System.out.println(data.keySet());
        for(String key: data.keySet()){
            System.out.println(key+ " : "+ data.get(key));
        }

    }
}
