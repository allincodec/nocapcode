package org.allincodec.java.collections;


import java.util.*;

public class CollectionTreeMap {



    public static void main(String[] args) {
        java.util.TreeMap<Integer, String> prices = new TreeMap<>();

        prices.put(100, "AAPL");
        prices.put(150, "GOOGL");
        prices.put(200, "TSLA");
        prices.put(250, "AMZN");
        prices.put(20, "Test");

        System.out.println(prices.floorEntry(170));
        System.out.println(prices.ceilingKey(170));
        System.out.println(prices.headMap(170));



    }
}
