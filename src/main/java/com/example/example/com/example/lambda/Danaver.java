package com.example.example.com.example.lambda;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Danaver {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

        List<Flight> lst=Arrays.asList(new Flight(101,"Delayed",1100,1130),
                new Flight(102,"OnTime",1400,1400),
                new Flight(103,"Delayed",1200,1500),
                new Flight(104,"OnTime",1100,1100));

        List<Flight> m=lst.stream().collect(Collectors.groupingBy(a->a.getStatus())).entrySet().stream()
                .flatMap(a->a.getValue().stream().
                        sorted((a1,b)->Integer.compare(a1.getExpArrTime(),b.getExpArrTime()))).collect(Collectors.toList());
        System.out.println(m);

        List<Flight> m1=lst.stream().collect(Collectors.groupingBy(a->a.getStatus())).entrySet().stream()
                .flatMap(a->a.getValue().stream().
                        sorted((a1,b)->Integer.compare(a1.getExpArrTime(),b.getExpArrTime()))).collect(Collectors.toList());


//        101, 1100,1130,Delayed
//        203, 1400,1400,Ontime
//        106, 1200,1200,Ontime
//        209, 1400,1500,Delayed
//
//
//        101, 1100,1130,Delayed
//        209, 1400,1500,Delayed
//        106, 1200,1200,Ontime
//        203, 1400,1400,Ontime

//        customer(id,name)  order(irder_id,id,amt,date)
//        customer who has max amt for each month
//
//        select c.id,max(o.amt) from customer c inner join order o on c.id=o.id group by date;

    }
}

class Flight
{
    int id;
    String status;
    int arrTime;
    int expArrTime;

    public Flight(int id, String status, int arrTime, int expArrTime) {
        this.id = id;
        this.status = status;
        this.arrTime = arrTime;
        this.expArrTime = expArrTime;
    }

    @Override
    public String toString() {
        return "Flight{" +
                "id=" + id +
                ", status='" + status + '\'' +
                ", arrTime=" + arrTime +
                ", expArrTime=" + expArrTime +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getArrTime() {
        return arrTime;
    }

    public void setArrTime(int arrTime) {
        this.arrTime = arrTime;
    }

    public int getExpArrTime() {
        return expArrTime;
    }

    public void setExpArrTime(int expArrTime) {
        this.expArrTime = expArrTime;
    }
}



