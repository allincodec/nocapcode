package org.allincodec;

import java.util.*;

public class DsAlgoMain {
    public record Value(String value, Integer timestamp) implements Comparable<Value>{

        @Override
        public int compareTo(Value other) {
            return other.timestamp().compareTo(timestamp);
        }
    }
    public static void main(String[] args) {
       TreeMap<String, List<Integer>> tm = new TreeMap<>();
       tm.get("");
    }
}