package models;

import java.util.ArrayList;

public class Shape {
    public ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p){
        points.add(p);
    }

    public double calculatePerimeter() {
        double per = 0;
        for (int i = 1; i < points.size(); i++) {
            per += points.get(i - 1).distance(points.get(i));
        }
        per += points.get(points.size() - 1).distance(points.get(0));
        return per;
    }

    public double getAverageSide(){

        return calculatePerimeter()/ points.size();


    }
    public double getLongest() {
        double mx = 0;
        for (int i = 0; i < points.size(); i++) {
            double d = points.get(i).distance(points.get((i + 1) % points.size()));
            if (d > mx) {
                mx = d;
            }
        }
        return mx;
    }

    // getAverageSide()

    // getLongestSide()
}