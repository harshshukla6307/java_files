class cylinder
{
    private int radius;
    private int height;
    //making a constructor in the program
    public cylinder(int radius,int height)
    {
        this.radius=radius;
        this.height=height;
    }
public int getradius()
{
    return radius;
}
public void setradius(int radius)
{
    this.radius=radius;
}
public int getheight()
{
    return height;
}
public void setheight(int height)
{
    this.height=height;
}
public double surface_area()
{
    return 2*3.14*radius*radius +2*3.14*radius*height;
}
public double volume()
{
    return 3.14*radius*radius;//we can also use Math.PI instead of the value of pi
}
//PROBLEM 2
}
class rectangle
{
    private int length;
    private int breadth;
    public rectangle()
    {
        this.length=4;
        this.breadth=5;
    }
    public rectangle(int length,int breadth)
    {
    this.length=length;
    this.breadth=breadth;
    }
    public int getlength()
{
    return length;
}
public void setlength(int length)
{
    this.length=length;
}
public int getbreadth()
{
    return breadth;
}
public void setbreadth(int breadth)
{
    this.breadth=breadth;
}
public int area()
{
return length*breadth;
}

}
class sphere
{
     private int radius;
    
    public sphere()
    {
        this.radius=4;
        
    }
    public sphere(int radius)
    {
    this.radius=radius;
    
    }
    public int getradius()
{
    return radius;
}
public void setradius(int radius)
{
    this.radius=radius;
}

public double volume()
{
return ((4/3)*(radius*radius*radius));
}
}
public class cwh_44
{
    public static void main(String args[])
    {
    cylinder mycylinder=new cylinder(5,12);// to use constructor we will use this by writing the values or passing the values of radius and height in the brackets
    mycylinder.setheight(12);
    int h=mycylinder.getheight();
    System.out.println(h);
    mycylinder.setradius(5);
    int r=mycylinder.getradius();
    System.out.println(r);
    //PROBLEM 2
    
    System.out.println(mycylinder.surface_area());
     System.out.println(mycylinder.volume());
     rectangle myrectangle=new rectangle();
     myrectangle.setlength(10);
     myrectangle.setbreadth(6);
     System.out.println(myrectangle.getlength());
     System.out.println(myrectangle.getbreadth());
     System.out.println(myrectangle.area());
     // for sphere 
     sphere mysphere=new sphere();
     mysphere.setradius(10);
     System.out.println(mysphere.getradius());
     System.out.println(mysphere.volume());
     

    

    }
}
