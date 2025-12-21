package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x=x;
        this.y=y;
    }

    public double distance(Point dest){
        double distx=dest.x-this.x;
        double disty=dest.y-this.y;
        return Math.sqrt(distx*distx+disty*disty);
    }

    public String toString(){
        return "Point("+x+", "+y+" )";
    }
}