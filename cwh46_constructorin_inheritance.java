class base1
{
    base1()//constructor for base class
    {
        System.out.println("i am a constructor of the base class");
    }
    base1(int x)//the derived class will noot run this constructor as it mainly runs the contructor without the input variable in the block
    {
        System.out.println("i am a overloadedconstructor with value of x as:"+x);
    }
    public int x;
    public int getx()
    {
        return x;
    }
    public void setx(int x)
    {
        this.x=x;
    }
}
class derived1 extends base1
{
    derived1()//constructor for the derived class
    {
    super(0);//this will make the derived class to run the constructor in the overloaded section of the base class
        System.out.println("i am a constructor of the derived class");
    }
    derived1(int x,int y)//to run this constructor will have to pass two values in the obejct execution class eg-:derived1(4,6)
    {
        super(x);
        System.out.println("i am an overloaded constructor of derived  with value of as y:"+y);
    }
  public int y;
  public int gety()
    {
        return y;
    }
    public void sety(int y)
    {
        this.y=y;
    }

}
class child_of_derived extends derived1
{
    child_of_derived()
    {
System.out.println("i am a child of the derived constructor");
    }
child_of_derived(int x,int y,int z)
    {
        super(x,y);
System.out.println("i am a child of the derived constructor with value of z:"+z);
    }
}
public class cwh46_constructorin_inheritance
{
    public static void main(String args[])
    {
    base1 b=new base1();
    derived1 d=new derived1(14,9);
    //in the above we will make another constructor for derived class otherwise it will automatically install the constructor of the base class
    //
    child_of_derived cd=new child_of_derived(1,2,3);
    }
}