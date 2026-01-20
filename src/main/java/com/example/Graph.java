package com.example;

// [B]08.03
import java.util.*;

public class Graph {
    private final Map<String, Set<String>> g = new HashMap<>();

    public void addVertex(String v) {
        g.putIfAbsent(v, new HashSet<>());
    }

    public void removeVertex(String v) {
        g.remove(v);
        for (Set<String> s : g.values()) s.remove(v);
    }

    public void addEdge(String a, String b) {
        addVertex(a);
        addVertex(b);
        g.get(a).add(b);
        g.get(b).add(a);
    }

    public void removeEdge(String a, String b) {
        if (g.containsKey(a)) g.get(a).remove(b);
        if (g.containsKey(b)) g.get(b).remove(a);
    }
}
