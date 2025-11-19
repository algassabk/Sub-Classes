package com.generalassembly.oop;

public class Main {
    public static void main(String[] args) {
        Shape t = new Triangle(3,4,5);
        Shape r = new Rectangle(4,5);
        Shape c = new Circle(4);
        Shape s = new Square(4);

        System.out.println(getCircumferenceAndArea(t));
        System.out.println(getCircumferenceAndArea(r));
        System.out.println(getCircumferenceAndArea(c));
        System.out.println(getCircumferenceAndArea(s));
    }
    private static String getCircumferenceAndArea(Shape shape){
       String type = shape.getClass().getSimpleName();
       return type + " circumference, area = " + shape.getCircumference() + "," + shape.getArea();
    }
}
