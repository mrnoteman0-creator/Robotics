class Point {

    int yCoordinate;
    int xCoordinate;
    public Point(int x, int y) {
        xCoordinate = x;
        yCoordinate = y;
    }


    public static void main(String[] args) {
        Point myPoint = new Point(5, 10);
        Point myPoint1 = new Point(10, 20);


        double distance = myPoint.getDistance(myPoint1);
        System.out.println("Distance: " + distance);
    }


    public double getDistance(Point toPoint) {
        int dx = toPoint.xCoordinate - this.xCoordinate;
        int dy = toPoint.yCoordinate - this.yCoordinate;
        return Math.sqrt(dx * dx + dy * dy);
    }
}