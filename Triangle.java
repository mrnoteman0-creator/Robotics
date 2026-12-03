class Triangle {
    int PointA;
    int PointB;
    int PointC;
    public Triangle(int a, int b, int c) {
        PointA = a;
        PointB = b;
        PointC = c;
    }
    
    
    public static void main(String[] args) {
        Triangle myTriangle = new Triangle(5, 10, 15);

        
        double perimeter = myTriangle.getPerimeter(myTriangle);
        System.out.println("Perimeter: " + perimeter);
    }


    public double getPerimeter(Triangle toTriangle) {
        int p1 = toTriangle.PointA;
        int p2 = toTriangle.PointB;
        int p3 = toTriangle.PointC;
        return p1 + p2 + p3;
    }
}
