package com.zehao.algroithms;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String args[]) {
        Map<String, String> map = new HashMap<>();
        map.put("a", "b");
        for (Map.Entry<String, String> entry: map.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }
    }

}
