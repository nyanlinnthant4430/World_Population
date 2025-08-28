package com.worldpopulation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;

public class main_ex1 {
    public static void main(String[]args)
    {
        ArrayList<People> alpeople=new ArrayList<>();
        alpeople.add(new People("Nyan Linn Thant","Male",18));
        alpeople.add(new People("Nyan","Male",20));
        alpeople.add(new People("Linn","Male",18));
        alpeople.add(new People("Thant","Male",19));

        alpeople.sort(Comparator.comparing(People::getAge).thenComparing(People::getGender));


        alpeople.set(0, new People("Pyae","Female",18));




        People p= alpeople.get(0);
        p.setName("Pyae");
        alpeople.set(0, p);

        alpeople.remove(0);

        LinkedList<People> llpeople= new LinkedList<>();

        for (People pl : alpeople) {
            System.out.println(pl.getName());
        }

    }
}
