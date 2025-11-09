class base
{
int x;
public int getx()
{
    System.out.println("i am setting x now");
    return x;
}
public void setx(int x)
{
    System.out.println("i am setting x now");
    this.x=x;
}
public void printme()
{
    System.out.println("i am a constructor");
}
}
class derived extends base//using extend keyword to inherit the properties of one class in another class
{
int y;
public int getY()
{
        return y;
}
public void setY(int x)
{
        this.y=y;
} 
}
public class cwh_45to52lect
{
    public static void main(String args[])
    {
        //creating an object of base class
        // we cannot call sety in the base class as it does not do inheritance of derived class
        //we can only call sety in the derived classs
    base b=new base();
    b.setx(4);
    System.out.println(b.getx());
    //to use the derived  class to inherit the properties of the base class
    //creating an object of derived class
    // both will return different values of x as given in the function or object
    derived a=new derived();
    a.setx(6);//inherited value of x of base class in the derived class
    a.setY(10);
    System.out.println(a.getx());
    System.out.println(a.getY());

    }
    
}

