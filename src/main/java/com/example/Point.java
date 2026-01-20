package com.example;

// [B]08.04
import java.util.*;

class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double dist() {
        return Math.sqrt(x * x + y * y);
    }
}

class Points {
    public static List<Point> sort(Point[] p) {
        PriorityQueue<Point> q =
                new PriorityQueue<>(Comparator.comparingDouble(Point::dist));
        q.addAll(Arrays.asList(p));

        List<Point> res = new ArrayList<>();
        while (!q.isEmpty()) res.add(q.poll());
        return res;
    }
}
