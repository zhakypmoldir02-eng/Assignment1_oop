package models;

import java.util.ArrayList;

public class Shape {
    // Container of Points
    private ArrayList<Point> points;

    public Shape() {
        this.points = new ArrayList<>();
    }

    // addPoint(Point) - adds to the container
    public void addPoint(Point point) {
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;
        int n = points.size();
        if (n < 2) {
            return 0;
        }

        for (int i = 0; i < n; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % n); // wraps around to the first point
            perimeter += current.distance(next);
        }

        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        int n = points.size();
        if (n < 2) {
            return 0;
        }
        return calculatePerimeter() / n;
    }

    // getLongestSide()
    public double getLongestSide() {
        double maxSide = 0;
        int n = points.size();
        if (n < 2) {
            return 0;
        }

        for (int i = 0; i < n; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % n);
            double dist = current.distance(next);
            if (dist > maxSide) {
                maxSide = dist;
            }
        }

        return maxSide;
    }
}
