package org;

import java.util.ArrayList;
import java.util.List;

public class FlatList {
    public static void main(String[] args) {
        List<List<String>> data = new ArrayList<>();
        data.add(List.of("Java", "Python"));
        data.add(List.of("C", "Java", "Kotlin"));
        data.add(List.of("Python", "C++"));

        List<String> flat = new ArrayList<>();
        for (List<String> inner : data) {
            flat.addAll(inner);
        }

        List<String> unique = new ArrayList<>();
        for (String s : flat) {
            if (!unique.contains(s)) {
                unique.add(s);
            }
        }

        for (int i = 0; i < unique.size() - 1; i++) {
            for (int j = 0; j < unique.size() - 1 - i; j++) {
                if (unique.get(j).length() > unique.get(j + 1).length()) {
                    String tmp = unique.get(j);
                    unique.set(j, unique.get(j + 1));
                    unique.set(j + 1, tmp);
                }
            }
        }

        System.out.println(unique);
    }
}
