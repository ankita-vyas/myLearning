package com.example.example.clonemethod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;



public class FailFastAndFailSafeIterator {

    public static void main(String args[])
    {
        CopyOnWriteArrayList<String> list=new CopyOnWriteArrayList<>(Arrays.asList("Ankita"));

//        List<String> list= Arrays.asList("Ankita","Rajesh");
        Iterator<String> itr=list.iterator();
                while (itr.hasNext()) {
            System.out.println(itr.next());
            list.add("Binu");
                    //List iterator traverse in both direction
                    //if we are using ArrayList then we can use iterator .remove method
        }
        for (String s : list) {
            System.out.println(s);
            list.add("Binu");
        }


    }
}
