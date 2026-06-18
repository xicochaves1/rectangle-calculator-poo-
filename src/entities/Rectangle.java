package entities;

public class Rectangle {
    public double widh;
    public double height;



    public double area (){
        return widh * height;
    }

    public double perimenter (){
        return 2* (widh + height);
    }

    public double diagonal(){
        return Math.sqrt((widh*widh)+(height*height));
    }




}
